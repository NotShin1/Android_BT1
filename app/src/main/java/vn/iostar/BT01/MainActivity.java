package vn.iostar.BT01;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivityLog";

    // Khai báo các thành phần UI
    private EditText edtNumbers;
    private Button btnProcess;

    // Các thành phần mới cho chức năng đảo ngược chuỗi
    private EditText edtStringInput;
    private Button btnReverse;
    private TextView tvReversedString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Code ẩn thanh tiêu đề và full screen
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_main);

        // Ánh xạ View từ layout
        edtNumbers = findViewById(R.id.edt_numbers);
        btnProcess = findViewById(R.id.btn_process);

        // Ánh xạ các View mới
        edtStringInput = findViewById(R.id.edt_string_input);
        btnReverse = findViewById(R.id.btn_reverse);
        tvReversedString = findViewById(R.id.tv_reversed_string);

        // Thiết lập sự kiện click cho button phân loại số
        btnProcess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = edtNumbers.getText().toString();
                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập vào một chuỗi số!", Toast.LENGTH_SHORT).show();
                    return;
                }
                processAndLogNumbers(input);
            }
        });

        // Thiết lập sự kiện click cho button đảo ngược chuỗi
        btnReverse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = edtStringInput.getText().toString();
                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Vui lòng nhập chuỗi để đảo ngược!", Toast.LENGTH_SHORT).show();
                    return;
                }
                reverseString(input);
            }
        });
    }

    private void processAndLogNumbers(String input) {
        // Sử dụng HashSet để lưu các số duy nhất
        Set<Integer> uniqueNumbers = new HashSet<>();

        // Tách chuỗi người dùng nhập dựa trên dấu phẩy
        String[] stringNumbers = input.split(",");
        for (String s : stringNumbers) {
            try {
                // Thêm số vào Set, các số trùng lặp sẽ tự động bị bỏ qua
                uniqueNumbers.add(Integer.parseInt(s.trim()));
            } catch (NumberFormatException e) {
                Log.w(TAG, "Giá trị không hợp lệ bị bỏ qua: " + s);
            }
        }

        // Tạo danh sách cho số chẵn và lẻ
        ArrayList<Integer> evenNumbers = new ArrayList<>();
        ArrayList<Integer> oddNumbers = new ArrayList<>();

        // Duyệt qua danh sách các số duy nhất và phân loại
        for (Integer number : uniqueNumbers) {
            if (number % 2 == 0) {
                evenNumbers.add(number);
            } else {
                oddNumbers.add(number);
            }
        }

        // Sắp xếp lại danh sách cho dễ nhìn (tùy chọn)
        Collections.sort(evenNumbers);
        Collections.sort(oddNumbers);

        // In kết quả ra Log.d
        Log.d(TAG, "Chuỗi người dùng nhập: " + input);
        Log.d(TAG, "Danh sách các số LẺ (duy nhất): " + oddNumbers.toString());
        Log.d(TAG, "Danh sách các số CHẴN (duy nhất): " + evenNumbers.toString());

        // Thông báo cho người dùng đã xử lý xong
        Toast.makeText(this, "Đã xử lý và loại bỏ số trùng lặp! Kiểm tra Logcat.", Toast.LENGTH_SHORT).show();
    }

    private void reverseString(String input) {
        List<String> words = Arrays.asList(input.split("\\s+"));
        Collections.reverse(words);
        String reversedString = String.join(" ", words);
        String finalString = reversedString.toUpperCase();

        tvReversedString.setText(finalString);
        Toast.makeText(this, finalString, Toast.LENGTH_LONG).show();
    }
}
