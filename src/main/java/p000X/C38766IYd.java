package p000X;

import android.view.View;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.IYd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38766IYd extends AbstractC42536KBi {
    public C2M9 A00;
    public String A01;
    public final C0M4 A02 = C271918d.A00(115345);

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        EnumC77263iL enumC77263iL;
        View view = super.A00;
        C06D.A02(view);
        AbstractC93744aC.A17(view.getContext());
        if (this.A01 == null) {
            this.A01 = C18P.A0i();
        }
        JLX jlx = (JLX) this.A02.get();
        String str = this.A01;
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = super.A01;
        View view2 = super.A00;
        C06D.A02(view2);
        boolean zA00 = AbstractC31971Xk.A00(view2.getContext());
        C2M9 c2m9 = this.A00;
        C24750yX.A0G(str, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(jlx.A00), C18M.A00(1847));
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, str);
            int iOrdinal = composerInitParamsSpec$ComposerLaunchSource.ordinal();
            int i = 1;
            if (iOrdinal == 0) {
                i = 5;
            } else if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 1) {
                    i = 999;
                }
            }
            C62112rg.A07(c62112rgA0A, "major_entry_point", i);
            c62112rgA0A.A0F("minor_entry_point");
            c62112rgA0A.A5N("is_chathead", Boolean.valueOf(zA00));
            if (c2m9 == null) {
                enumC77263iL = EnumC77263iL.A0L;
            } else {
                int iOrdinal2 = c2m9.ordinal();
                if (iOrdinal2 == 12) {
                    enumC77263iL = EnumC77263iL.A03;
                } else if (iOrdinal2 == 13) {
                    enumC77263iL = EnumC77263iL.A02;
                } else if (iOrdinal2 == 0) {
                    enumC77263iL = EnumC77263iL.A0G;
                } else if (iOrdinal2 == 1) {
                    enumC77263iL = EnumC77263iL.A0C;
                } else if (iOrdinal2 == 23) {
                    enumC77263iL = EnumC77263iL.A0E;
                }
            }
            AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}
