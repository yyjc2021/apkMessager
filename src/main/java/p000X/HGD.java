package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGD implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C34655Gd8 A01;
    public final /* synthetic */ String A02;

    public HGD(C34655Gd8 c34655Gd8, String str, int i) {
        this.A01 = c34655Gd8;
        this.A02 = str;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        EnumC36231hP enumC36231hP;
        C34655Gd8 c34655Gd8 = this.A01;
        FOT fot = C34655Gd8.A0I;
        C36621i4 c36621i4 = (C36621i4) C273418w.A0D(c34655Gd8.A08);
        String str = this.A02;
        if (str == null || !str.equals(EnumC32463FLf.A06.toString())) {
            enumC36231hP = C34655Gd8.A0K;
        } else {
            C273418w.A0G(c34655Gd8.A05);
            if (C30367EJz.A00(c34655Gd8.A02)) {
                enumC36231hP = EnumC36231hP.A06;
            }
        }
        int i = this.A00;
        C24750yX.A0G(enumC36231hP, 1);
        C36641i6 c36641i6 = (C36641i6) C273418w.A0D(c36621i4.A00);
        ECF.A0M(c36641i6.A00).A09(C18M.A00(792));
        return C36641i6.A01(enumC36231hP, c36641i6, null, String.valueOf(i));
    }
}
