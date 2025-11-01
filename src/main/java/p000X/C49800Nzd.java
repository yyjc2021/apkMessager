package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Nzd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49800Nzd implements InterfaceC44533KyF {
    public final /* synthetic */ View.OnClickListener A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ MigColorScheme A02;
    public final /* synthetic */ C36624HaZ A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ List A0D;

    public C49800Nzd(View.OnClickListener onClickListener, C41681s6 c41681s6, MigColorScheme migColorScheme, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, List list) {
        this.A01 = c41681s6;
        this.A02 = migColorScheme;
        this.A0B = str;
        this.A0C = str2;
        this.A0D = list;
        this.A08 = str3;
        this.A09 = str4;
        this.A0A = str5;
        this.A06 = num;
        this.A07 = num2;
        this.A00 = onClickListener;
        this.A05 = interfaceC44543KyP;
        this.A03 = c36624HaZ;
        this.A04 = interfaceC44543KyP2;
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        AbstractC36680HbT.A00(this.A03, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), "permission_check_canceled"), this.A04);
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C41681s6 c41681s6 = this.A01;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A0B;
        String str2 = this.A0C;
        ImmutableList immutableListA0d = C18N.A0d(this.A0D);
        String str3 = this.A08;
        String str4 = this.A09;
        String str5 = this.A0A;
        C42007Jtf.A03(this.A00, c41681s6, migColorScheme, immutableListA0d, this.A06, this.A07, str, str2, str3, str4, str5);
        InterfaceC44543KyP interfaceC44543KyP = this.A05;
        AbstractC36680HbT.A00(this.A03, C44871L9k.A01, interfaceC44543KyP);
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        AbstractC36680HbT.A00(this.A03, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), "permission_not_grant"), this.A04);
    }
}
