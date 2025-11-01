package p000X;

import android.content.Context;
import java.io.File;

/* renamed from: X.Pt4 */
/* loaded from: classes10.dex */
public final class C52768Pt4 {
    public Context A00;
    public QK8 A01;
    public String A02;

    public final File A00(String str) {
        QK8 qk8 = this.A01;
        if (qk8 != null) {
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            if (!C24750yX.A0W("content", 1, str)) {
                File fileA0G = AnonymousClass001.A0G(str);
                Context context = this.A00;
                String str2 = this.A02;
                File file = null;
                if (context != null && str2 != null && str2.length() != 0 && str.length() != 0) {
                    File fileA00 = AbstractC53233Q8g.A00(context, str2, str);
                    if (AbstractC54086QoK.A0B(fileA00)) {
                        file = fileA00;
                    }
                }
                if (!AbstractC54086QoK.A0B(fileA0G)) {
                    return file;
                }
                if (file == null) {
                    AbstractC93754aD.A1N(context, str2, 1);
                    QK8.A00(qk8, new RV8(context, qk8, str, str2));
                    return null;
                }
            }
        }
        return null;
    }
}
