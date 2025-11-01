package p000X;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* loaded from: classes8.dex */
public final class KYZ implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$profilePhotoWithSizeVito2$lambda$11$lambda$10$$inlined$tracePoint$3";
    public final /* synthetic */ float A00;
    public final /* synthetic */ C40334JAd A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ I18 A03;
    public final /* synthetic */ C03G A04;

    public KYZ(C40334JAd c40334JAd, C41797Jnk c41797Jnk, I18 i18, C03G c03g, float f) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = i18;
        this.A01 = c40334JAd;
        this.A00 = f;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0101: IGET (r1 I:X.Jnk) = (r6 I:X.KYZ) X.KYZ.A02 X.Jnk, block:B:57:0x0101 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:2:0x0000, B:4:0x0023, B:6:0x002b, B:9:0x0033, B:47:0x00e0, B:48:0x00e4, B:50:0x00e8, B:51:0x00ea, B:10:0x0058, B:55:0x00ff, B:11:0x0062, B:13:0x0078, B:14:0x007a, B:15:0x0082, B:16:0x0085, B:18:0x008c, B:19:0x0092, B:22:0x009c, B:24:0x00a0, B:26:0x00a4, B:30:0x00ab, B:32:0x00b2, B:34:0x00b6, B:36:0x00ba, B:39:0x00bf, B:46:0x00d8, B:54:0x00f7, B:44:0x00d2, B:45:0x00d5, B:53:0x00f2), top: B:59:0x0000 }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.KYZ] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r6;
        C53G c53gA0E;
        C53V c53vA00;
        float fA02;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_image_options_creation");
            C03G c03g = this.A04;
            I18 i18 = this.A03;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i18).A04;
            C40334JAd c40334JAd = this.A01;
            EnumC39932IxF enumC39932IxF = i18.A07;
            float f = this.A00;
            boolean z = i18.A0E;
            boolean z2 = i18.A0F;
            Drawable drawable = i18.A03;
            boolean z3 = i18.A0G;
            if (i18.A09 == null) {
                throw AnonymousClass001.A0O();
            }
            C4ZN c4zn = i18.A0A;
            if (drawable == null) {
                int iOrdinal = enumC39932IxF.ordinal();
                if (iOrdinal == 0) {
                    C62O c62oA0j = AbstractC36438HSt.A0j();
                    c62oA0j.setShape(1);
                    c62oA0j.setColor(c40334JAd.A00(EnumC41571rt.A0t));
                    c53gA0E = AbstractC165607oQ.A0E();
                    ((HTF) c53gA0E).A05 = z ? C53V.A06 : C53V.A05;
                    c53gA0E.A07(c62oA0j);
                    ((HTF) c53gA0E).A0A = c4zn;
                    if (c4zn != null) {
                        ((HTF) c53gA0E).A0A = c4zn;
                    }
                    AbstractC36438HSt.A1K(c41797Jnk, AbstractC22352AkD.A0G(c53gA0E), "profile_photo_image_options_creation", c03g);
                }
                if (iOrdinal != 1) {
                    throw AnonymousClass002.A05(enumC39932IxF, "Unknown Style: ", AnonymousClass001.A0k());
                }
                int iA00 = C0CS.A00(C41681s6.A00(c41681s6), f);
                C62O c62oA0j2 = AbstractC36438HSt.A0j();
                c62oA0j2.setShape(0);
                fA02 = iA00;
                c62oA0j2.setCornerRadius(fA02);
                c62oA0j2.setColor(c40334JAd.A00(EnumC41571rt.A0t));
                c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A07(c62oA0j2);
            } else {
                c53gA0E = AbstractC165607oQ.A0E();
                boolean z4 = false;
                c53gA0E.A01 = z2 ? JCN.A00(C0RG.A0N) : 0;
                c53gA0E.A07(drawable);
                c53gA0E.A0M = !z3 && ((drawable instanceof BitmapDrawable) || (drawable instanceof NinePatchDrawable) || (drawable instanceof ColorDrawable));
                c53gA0E.A05(drawable);
                if (!z3 && ((drawable instanceof BitmapDrawable) || (drawable instanceof NinePatchDrawable) || (drawable instanceof ColorDrawable))) {
                    z4 = true;
                }
                c53gA0E.A0L = z4;
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                c53gA0E.A0E = interfaceC84623wX;
                c53gA0E.A0D = interfaceC84623wX;
                int iOrdinal2 = enumC39932IxF.ordinal();
                if (iOrdinal2 == 0) {
                    c53vA00 = z ? C53V.A06 : C53V.A05;
                    ((HTF) c53gA0E).A05 = c53vA00;
                    if (c4zn != null) {
                    }
                    AbstractC36438HSt.A1K(c41797Jnk, AbstractC22352AkD.A0G(c53gA0E), "profile_photo_image_options_creation", c03g);
                }
                if (iOrdinal2 != 1) {
                    throw AnonymousClass002.A05(enumC39932IxF, "Unknown Style: ", AnonymousClass001.A0k());
                }
                fA02 = AbstractC36435HSq.A02(C41681s6.A00(c41681s6), f);
            }
            c53vA00 = C53U.A00(fA02);
            ((HTF) c53gA0E).A05 = c53vA00;
            if (c4zn != null) {
            }
            AbstractC36438HSt.A1K(c41797Jnk, AbstractC22352AkD.A0G(c53gA0E), "profile_photo_image_options_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r6.A02, "profile_photo_image_options_creation");
            throw th;
        }
    }
}
