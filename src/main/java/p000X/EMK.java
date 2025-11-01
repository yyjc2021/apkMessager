package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class EMK {
    public long A01;
    public View.OnClickListener A02;
    public View.OnLongClickListener A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public String A07 = "";
    public int A00 = 1;

    public static EMK A00(C30417EMf c30417EMf, String str) {
        EMK emkA02 = c30417EMf.A02();
        emkA02.A01 = str.hashCode();
        emkA02.A07 = str;
        return emkA02;
    }

    public final C1086258j A01() {
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
        C24750yX.A0D(interfaceC90634Ku);
        long j = this.A01;
        String str = this.A07;
        String str2 = this.A05;
        int i = this.A00;
        View.OnClickListener onClickListener = this.A02;
        View.OnLongClickListener onLongClickListener = this.A03;
        MigColorScheme migColorScheme = this.A04;
        String str3 = this.A06;
        if (migColorScheme != null) {
            return new C1086258j(onClickListener, onLongClickListener, interfaceC90634Ku, null, migColorScheme, str, str2, null, str3, i, j, true);
        }
        throw AnonymousClass001.A0O();
    }
}
