package com.example.yogaapp;

import java.util.ArrayList;
import java.util.List;
import com.example.yogaapp.model.YogaPose;

public class YogaData {
    public static List<YogaPose> getAllPoses() {
        List<YogaPose> list = new ArrayList<>();

        list.add(new YogaPose("Tư thế Cái cây (Vrksasana)",
                "Tăng cường khả năng thăng bằng, giúp tập trung tinh thần và làm săn chắc cơ chân, đùi và cột sống.",
                "1. Đứng thẳng, hai chân khép lại, thả lỏng tay dọc theo cơ thể.\n" +
                        "2. Dồn trọng lượng cơ thể sang chân trái.\n" +
                        "3. Gập đầu gối phải, đặt bàn chân phải lên đùi trong của chân trái (tránh đặt lên khớp gối).\n" +
                        "4. Chắp hai tay trước ngực hoặc vươn cao qua đầu.\n" +
                        "5. Giữ thăng bằng, mắt nhìn vào một điểm cố định phía trước.\n" +
                        "6. Hít thở đều trong 30-60 giây rồi đổi bên.",
                R.drawable.img_tree, R.raw.vid_tree));

        list.add(new YogaPose("Tư thế Chó úp mặt (Adho Mukha)",
                "Kéo dãn toàn bộ cơ thể, đặc biệt là gân kheo, vai và bắp chân. Tăng cường lưu thông máu lên não, giảm căng thẳng.",
                "1. Quỳ trên cả hai chân và hai tay (tư thế cái bàn), đầu gối mở rộng bằng hông.\n" +
                        "2. Hít vào, tì các ngón chân xuống sàn.\n" +
                        "3. Thở ra, nâng đầu gối lên khỏi sàn, đẩy hông lên cao và ra sau để tạo thành hình chữ V ngược.\n" +
                        "4. Cố gắng duỗi thẳng chân và hạ gót chân xuống sàn (nếu có thể).\n" +
                        "5. Giữ đầu giữa hai cánh tay, mắt nhìn về phía rốn.",
                R.drawable.img_downdog, R.raw.vid_downdog));

        list.add(new YogaPose("Tư thế Em bé (Balasana)",
                "Tư thế nghỉ ngơi, giúp giải tỏa căng thẳng, kéo dãn nhẹ nhàng vùng lưng dưới, hông và đùi.",
                "1. Quỳ gối trên thảm, ngồi lên gót chân.\n" +
                        "2. Mở rộng đầu gối bằng vai, hai ngón cái chạm nhau.\n" +
                        "3. Thở ra, gập người về phía trước giữa hai đùi.\n" +
                        "4. Vươn thẳng hai tay qua đầu hoặc để dọc theo thân mình.\n" +
                        "5. Thả lỏng vai, trán chạm thảm và hít thở sâu.",
                R.drawable.img_child, R.raw.vid_child));

        list.add(new YogaPose("Tư thế Cái ghế (Utkatasana)",
                "Tác động mạnh vào cơ đùi trước, mông và bắp chân. Kích thích tim mạch và cơ hoành.",
                "1. Đứng thẳng, hai chân khép lại hoặc mở rộng bằng hông.\n" +
                        "2. Hít vào, vươn hai tay lên cao song song với nhau.\n" +
                        "3. Thở ra, gập đầu gối, hạ hông xuống như đang ngồi trên một chiếc ghế ảo.\n" +
                        "4. Giữ lưng thẳng, trọng lượng dồn vào gót chân.\n" +
                        "5. Giữ tư thế trong 30 giây đến 1 phút.",
                R.drawable.img_chair, R.raw.vid_tree));

        list.add(new YogaPose("Tư thế Tấm ván (Plank)",
                "Xây dựng sức mạnh cơ lõi (cơ bụng), vai và cánh tay. Giúp bụng phẳng eo thon.",
                "1. Bắt đầu ở tư thế chống đẩy, hai tay đặt dưới vai.\n" +
                        "2. Duỗi thẳng hai chân ra sau, kiễng ngón chân.\n" +
                        "3. Giữ cơ thể nằm trên một đường thẳng từ đầu đến gót chân.\n" +
                        "4. Siết chặt cơ bụng và cơ đùi, không để lưng bị võng xuống.\n" +
                        "5. Giữ tư thế lâu nhất có thể, hít thở đều.",
                R.drawable.img_plank, R.raw.vid_tree));

        list.add(new YogaPose("Tư thế Rắn hổ mang (Cobra)",
                "Mở rộng lồng ngực, tăng cường sức mạnh cột sống, giảm đau lưng nhẹ và kích thích tiêu hóa.",
                "1. Nằm sấp trên thảm, hai chân duỗi thẳng, mu bàn chân úp xuống.\n" +
                        "2. Đặt hai bàn tay dưới vai, khép khuỷu tay vào sát cơ thể.\n" +
                        "3. Hít vào, nhấn bàn tay xuống sàn, từ từ nâng đầu và ngực lên.\n" +
                        "4. Giữ hông áp sát xuống sàn, vai thả lỏng xa tai.\n" +
                        "5. Giữ tư thế 15-30 giây rồi thở ra hạ người xuống.",
                R.drawable.img_cobra, R.raw.vid_cobra));

        list.add(new YogaPose("Tư thế Cây cầu (Bridge)",
                "Làm săn chắc cơ mông, đùi sau. Giúp mở rộng ngực, tốt cho tuyến giáp và giảm đau lưng.",
                "1. Nằm ngửa, gập đầu gối, hai bàn chân đặt trên sàn cách nhau bằng hông.\n" +
                        "2. Hai tay để dọc theo thân, lòng bàn tay úp xuống.\n" +
                        "3. Hít vào, nhấn bàn chân và tay xuống sàn, nâng hông lên cao.\n" +
                        "4. Có thể đan hai tay dưới lưng để mở rộng ngực thêm.\n" +
                        "5. Giữ tư thế trong 30 giây đến 1 phút.",
                R.drawable.img_bridge, R.raw.vid_bridge));

        list.add(new YogaPose("Tư thế Tam giác (Triangle)",
                "Kéo dãn lườn, hông, gân kheo và bắp chân. Cải thiện sự linh hoạt của cột sống.",
                "1. Đứng mở rộng hai chân (khoảng 1m).\n" +
                        "2. Xoay bàn chân phải ra ngoài 90 độ, chân trái xoay nhẹ vào trong.\n" +
                        "3. Dang hai tay sang ngang bằng vai.\n" +
                        "4. Nghiêng người sang phải, tay phải chạm vào ống chân hoặc sàn, tay trái vươn thẳng lên trời.\n" +
                        "5. Mắt nhìn theo tay trái. Giữ 30 giây rồi đổi bên.",
                R.drawable.img_triangle, R.raw.vid_triangle));

        list.add(new YogaPose("Tư thế Con lạc đà (Camel)",
                "Uốn lưng sâu, mở rộng lồng ngực và vai. Tăng cường năng lượng và cải thiện tư thế.",
                "1. Quỳ gối trên thảm, mở rộng bằng hông.\n" +
                        "2. Đặt hai tay lên vùng lưng dưới để hỗ trợ.\n" +
                        "3. Hít vào, ưỡn ngực, ngả người ra sau.\n" +
                        "4. Nếu có thể, đưa tay nắm lấy gót chân.\n" +
                        "5. Thả lỏng cổ (nếu không đau cổ), giữ tư thế 30 giây.",
                R.drawable.img_camel, R.raw.vid_triangle));

        list.add(new YogaPose("Tư thế Cánh cung (Bow)",
                "Massage cơ quan nội tạng, giảm mỡ bụng và tăng sự linh hoạt cho toàn bộ vùng lưng.",
                "1. Nằm sấp, gập hai đầu gối, đưa gót chân về phía mông.\n" +
                        "2. Vòng hai tay ra sau nắm lấy cổ chân.\n" +
                        "3. Hít vào, đá chân ra sau và lên cao để kéo ngực rời khỏi sàn.\n" +
                        "4. Mắt nhìn thẳng, cơ thể uốn cong như cánh cung.\n" +
                        "5. Giữ 15-20 giây rồi thả lỏng.",
                R.drawable.img_bow, R.raw.vid_tree));

        list.add(new YogaPose("Tư thế Ngồi gập mình (Seated Forward Bend)",
                "Làm dịu tâm trí, kéo dãn cột sống, vai và gân kheo sâu.",
                "1. Ngồi thẳng lưng, hai chân duỗi thẳng phía trước.\n" +
                        "2. Hít vào, vươn hai tay lên cao để kéo dãn cột sống.\n" +
                        "3. Thở ra, gập người về phía trước từ hông (không phải từ eo).\n" +
                        "4. Tay nắm lấy bàn chân hoặc ống chân.\n" +
                        "5. Hít thở sâu, mỗi lần thở ra cố gắng gập sâu hơn một chút.",
                R.drawable.img_forward, R.raw.vid_tree));

        list.add(new YogaPose("Tư thế Con thuyền (Boat)",
                "Tập trung vào cơ bụng, giúp giảm mỡ bụng và tăng cường cơ gập hông.",
                "1. Ngồi trên thảm, gập đầu gối, bàn chân đặt trên sàn.\n" +
                        "2. Hơi ngả người ra sau, giữ lưng thẳng.\n" +
                        "3. Nâng chân lên khỏi sàn sao cho bắp chân song song với sàn (hoặc duỗi thẳng chân).\n" +
                        "4. Duỗi thẳng hai tay về phía trước song song với sàn.\n" +
                        "5. Giữ thăng bằng trên mông, siết chặt bụng trong 30 giây.",
                R.drawable.img_boat, R.raw.vid_boat));

        list.add(new YogaPose("Tư thế Bồ câu (Pigeon)",
                "Mở hông cực tốt, giải tỏa căng thẳng tích tụ ở vùng hông và lưng dưới.",
                "1. Bắt đầu từ tư thế Chó úp mặt hoặc cái bàn.\n" +
                        "2. Đưa đầu gối phải về phía cổ tay phải, bàn chân phải về phía cổ tay trái.\n" +
                        "3. Duỗi thẳng chân trái ra sau, mu bàn chân úp xuống.\n" +
                        "4. Giữ hông cân bằng, hít vào thẳng lưng hoặc thở ra gập người về phía trước.\n" +
                        "5. Giữ 1-3 phút rồi đổi bên.",
                R.drawable.img_pigeon, R.raw.vid_tree));

        list.add(new YogaPose("Tư thế Hoa sen (Lotus)",
                "Tư thế ngồi thiền cổ điển, giúp tĩnh tâm và làm linh hoạt khớp gối, mắt cá chân.",
                "1. Ngồi trên thảm, duỗi thẳng chân.\n" +
                        "2. Gập đầu gối phải, đặt bàn chân phải lên đùi trái, gót chân sát bụng.\n" +
                        "3. Gập đầu gối trái, đặt bàn chân trái lên đùi phải.\n" +
                        "4. Giữ lưng thẳng, tay đặt lên gối, ngón cái chạm ngón trỏ (Thủ ấn).\n" +
                        "5. Nhắm mắt và tập trung vào hơi thở.",
                R.drawable.img_lotus, R.raw.vid_lotus));

        list.add(new YogaPose("Tư thế Xác chết (Savasana)",
                "Tư thế thư giãn cuối buổi tập, giúp cơ thể phục hồi năng lượng và tâm trí bình an.",
                "1. Nằm ngửa trên thảm, hai chân tách rộng bằng vai, ngón chân đổ sang hai bên.\n" +
                        "2. Hai tay để dọc theo thân, cách người một khoảng, lòng bàn tay ngửa.\n" +
                        "3. Nhắm mắt lại, thả lỏng toàn bộ cơ thể từ đầu đến chân.\n" +
                        "4. Hít thở tự nhiên và loại bỏ mọi suy nghĩ.\n" +
                        "5. Nằm thư giãn trong 5-10 phút.",
                R.drawable.img_corpse, R.raw.vid_corpse));

        return list;
    }

    public static YogaPose getPoseByName(String name) {
        for (YogaPose pose : getAllPoses()) {
            if (pose.name.toLowerCase().contains(name.toLowerCase())) {
                return pose;
            }
        }
        return null;
    }
}