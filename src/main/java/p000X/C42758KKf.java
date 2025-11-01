package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KKf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42758KKf implements InterfaceC44489KxW {
    public Drawable A00;
    public Integer A01;
    public Function0 A02;

    @Override // p000X.InterfaceC44489KxW
    public Integer BOH() {
        switch (this.A01.intValue()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return C0RG.A00;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44489KxW
    public /* bridge */ /* synthetic */ Object BOf(InterfaceC44222Kt4 interfaceC44222Kt4, InterfaceC44488KxV interfaceC44488KxV) {
        Drawable drawable = this.A00;
        C29Y c29y = C29X.A02;
        long jA08 = AbstractC22358AkJ.A08();
        Integer num = C0RG.A00;
        return new C25269BtP(drawable, ImageView.ScaleType.CENTER_CROP, AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165637oT.A0S(AbstractC165647oU.A0P(null, num, 0, jA08), num, C28u.CENTER), C0RG.A01, false, 2), C43982KoZ.A00(this, 16), 2));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42758KKf) {
                C42758KKf c42758KKf = (C42758KKf) obj;
                if (!C24750yX.areEqual(this.A00, c42758KKf.A00) || this.A01 != c42758KKf.A01 || !C24750yX.areEqual(this.A02, c42758KKf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        Integer num = this.A01;
        return C18N.A07(this.A02, (AbstractC36440HSv.A0A(num, AbstractC40519JHm.A00(num), iA06) + AbstractC56782gY.A00()) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiStartAddOn(startDrawable=");
        Drawable drawable = this.A00;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("CachedDrawable(wrappedDrawable=");
        sbA0k2.append(drawable);
        sbA0k.append((Object) AnonymousClass001.A0g(sbA0k2, ')'));
        sbA0k.append(", visibilityRule=");
        Integer num = this.A01;
        sbA0k.append(num != null ? AbstractC40519JHm.A00(num) : StrictModeDI.empty);
        AbstractC165647oU.A1K(sbA0k, ", isClickable=");
        sbA0k.append(", onClick=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
