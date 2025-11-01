package p000X;

import android.app.Activity;
import android.widget.TextView;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class N01 {
    public static N01 A03;
    public static boolean A04;
    public TextView A00;
    public LinkedList A02 = C18N.A11();
    public StringBuilder A01 = AnonymousClass001.A0k();

    public void A00(String str) {
        if (!A04 || this.A00 == null) {
            return;
        }
        int i = 0;
        for (String str2 : AbstractC10760Rg.A0Z(str, "\n").split("\n")) {
            this.A02.add(str2);
        }
        StringBuilder sb = this.A01;
        sb.setLength(0);
        while (true) {
            LinkedList linkedList = this.A02;
            if (i >= linkedList.size()) {
                ((Activity) this.A00.getContext()).runOnUiThread(new RunnableC50047OAl(this, sb.toString()));
                return;
            } else {
                sb.append(AbstractC44810L6p.A0t(linkedList, i));
                sb.append("\n");
                i++;
            }
        }
    }
}
