package p000X;

import com.facebook.messaging.montage.viewer.MontageViewerFragment;

/* renamed from: X.GgJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34842GgJ implements HMQ {
    public final /* synthetic */ FZM A00;
    public final /* synthetic */ C27501CwE A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C34842GgJ(FZM fzm, C27501CwE c27501CwE, String str, String str2) {
        this.A03 = str;
        this.A00 = fzm;
        this.A02 = str2;
        this.A01 = c27501CwE;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) throws NumberFormatException {
        EnumC30349EJg enumC30349EJg;
        String str = this.A03;
        boolean zEquals = "https://m.facebook.com/coronavirus_info/".equals(str);
        String str2 = this.A02;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_interactive_feedback");
        boolean zIsSampled = c62112rgA0A.isSampled();
        if (zEquals) {
            if (zIsSampled) {
                enumC30349EJg = EnumC30349EJg.A01;
                c62112rgA0A.A5q(enumC30349EJg, "action");
                AbstractC165617oR.A13(c62112rgA0A, str2);
            }
        } else if (zIsSampled) {
            enumC30349EJg = EnumC30349EJg.A07;
            c62112rgA0A.A5q(enumC30349EJg, "action");
            AbstractC165617oR.A13(c62112rgA0A, str2);
        }
        MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A01.A00.get();
        if (montageViewerFragment != null) {
            MontageViewerFragment.A0d(montageViewerFragment, str);
        }
    }
}
