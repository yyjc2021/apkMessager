package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;

/* renamed from: X.6DT */
/* loaded from: classes4.dex */
public abstract class C6DT {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C6Fg A00(C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC163147jy interfaceC163147jy, int i) {
        Uri uriAgS;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() > 0 && c6dj.AZp(0) == 6 && C6DK.A02(interfaceC165077nI, i) && (uriAgS = interfaceC163147jy.AgS(c6dj)) != null) {
                String string = ecs.mResultSet.getString(0, 171);
                C2N6.A07(string, "id");
                String string2 = ecs.mResultSet.getString(0, 11);
                if (string2 == null) {
                    string2 = "";
                }
                long jA0A = AbstractC93754aD.A0A(ecs.mResultSet.getNullableLong(0, 12));
                String string3 = ecs.mResultSet.getString(0, 21);
                if (string3 == null) {
                    string3 = "*/*";
                }
                int integer = ecs.mResultSet.getInteger(0, 222);
                C6Fg c6Fg = new C6Fg();
                c6Fg.A00 = AbstractC93734aB.A0y(new Doc(uriAgS, string2, string, string3, integer, jA0A));
                return c6Fg;
            }
        }
        return null;
    }
}
