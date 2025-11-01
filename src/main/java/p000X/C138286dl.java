package p000X;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.6dl */
/* loaded from: classes4.dex */
public final class C138286dl extends AbstractC36482HUz implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A08(C138286dl.class, "create_profile_video_android");
    public static final String __redex_internal_original_name = "OverlayImagePlugin";
    public int A00;
    public final ImageView A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C138286dl(Context context) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        this.A00 = 2;
        A0D(C01932._name_removed__res_0x7f1e0165);
        this.A01 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05dc);
        A0g(new C186198pb(this, 32));
    }

    public static final void A00(C6IX c6ix, C138286dl c138286dl) {
        int i;
        int iOrdinal = c6ix.ordinal();
        if (iOrdinal == 4 || iOrdinal == 7 || iOrdinal == 6) {
            if (c138286dl.A00 != 1) {
                c138286dl.A01.setVisibility(0);
            }
            c138286dl.A00 = 1;
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 5) {
            i = c138286dl.A00;
            if (i == 1 || i == 3) {
                c138286dl.A00 = 3;
                return;
            }
        } else {
            i = c138286dl.A00;
        }
        if (i != 2) {
            c138286dl.A01.setVisibility(8);
        }
        c138286dl.A00 = 2;
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return __redex_internal_original_name;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        ImageView imageView = this.A01;
        imageView.setVisibility(8);
        AnonymousClass540 anonymousClass540 = C5LL.A02;
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(InterfaceC84623wX.A01);
        AbstractC1286864n.A05(imageView, new C53F(c53gA00), anonymousClass540, A02);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        Object obj;
        boolean z2;
        C6IX c6ixB6L;
        C24750yX.A0G(c6j9, 0);
        ImmutableMap immutableMap = c6j9.A04;
        if (immutableMap != null) {
            String strA00 = AbstractC165597oP.A00(67);
            if (immutableMap.containsKey(strA00) && (((z2 = (obj = immutableMap.get(strA00)) instanceof Uri)) || (obj instanceof C2CD))) {
                if (z2) {
                    C53G c53gA00 = C53T.A00(C53F.A0P);
                    c53gA00.A01(InterfaceC84623wX.A01);
                    AbstractC1286864n.A01((Uri) obj, this.A01, new C53F(c53gA00), A02);
                } else if (obj instanceof C2CD) {
                    InterfaceC162197iL interfaceC162197iLA01 = C53Y.A01((C2CD) obj);
                    C53G c53gA002 = C53T.A00(C53F.A0P);
                    c53gA002.A01(InterfaceC84623wX.A01);
                    AbstractC1286864n.A05(this.A01, new C53F(c53gA002), interfaceC162197iLA01, A02);
                }
                L6Q l6q = ((AbstractC36482HUz) this).A08;
                if (l6q == null || (c6ixB6L = l6q.B6L()) == null) {
                    return;
                }
                A00(c6ixB6L, this);
                return;
            }
        }
        this.A0D = true;
    }
}
