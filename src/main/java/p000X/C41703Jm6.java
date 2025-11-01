package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.search.UniversalSearchView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jm6 */
/* loaded from: classes8.dex */
public final class C41703Jm6 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC44610KzU A06;
    public C2B8 A07;
    public C43961wV A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public static final EnumC34131dQ A0C = EnumC34131dQ.A0h;
    public static final EnumC34131dQ A0D = EnumC34131dQ.A0i;
    public static final EnumC34131dQ A0E = EnumC34131dQ.A2J;
    public static final EnumC34131dQ A0G = EnumC34131dQ.A2M;
    public static final EnumC34131dQ A0F = EnumC34131dQ.A6g;
    public static final EnumC45771zl A0H = EnumC45771zl.SIZE_32;

    /* JADX WARN: Removed duplicated region for block: B:61:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C41703Jm6 c41703Jm6) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(c41703Jm6.A00, 66203);
        C40678JNv c40678JNv = (C40678JNv) AbstractC272018e.A05(115387);
        LithoView lithoView = ((UniversalSearchView) c41703Jm6.A08.A01()).A00;
        C41681s6 c41681s6 = lithoView != null ? lithoView.A0A : null;
        boolean zA1a = AbstractC36439HSu.A1a(c41703Jm6.A05);
        if (c41703Jm6.A0A) {
            z = AbstractC36439HSu.A1a(c41703Jm6.A05);
        }
        if (c41681s6 != null) {
            ITC itc = new ITC();
            C38325IHa c38325IHa = new C38325IHa(itc, c41681s6, 0, 0);
            c38325IHa.A03 = new String[]{"backIcon", "clearIcon", "colorScheme", "fbUserSession", "hintText", "hintTextColor", "iconColor", "initialQuery", "metaAiSend", "showBackButton"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(10);
            c38325IHa.A02 = bitSetA1D;
            c38325IHa.A01 = itc;
            c38325IHa.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            itc.A09 = fbUserSession;
            bitSetA1D.set(3);
            c38325IHa.A20(AnonymousClass277.TOP, 0);
            Context context = c41681s6.A0C;
            c38325IHa.A19(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039));
            C2B8 c2b8 = c41703Jm6.A07;
            C2B8 c2b82 = C2B8.A0S;
            boolean zA1W = C18O.A1W(c2b8, c2b82);
            ITC itc2 = c38325IHa.A01;
            itc2.A0I = zA1W;
            BitSet bitSet = c38325IHa.A02;
            bitSet.set(9);
            itc2.A0E = c41703Jm6.A09;
            bitSet.set(7);
            itc2.A0A = c41703Jm6.A06;
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(c41703Jm6.A03);
            EnumC34131dQ enumC34131dQ = ((C53532a3) C272118f.A01(65555)).A01() ? A0D : A0C;
            EnumC45771zl enumC45771zl = A0H;
            int iA05 = c45761zkA0D.A05(enumC34131dQ, enumC45771zl);
            ITC itc3 = c38325IHa.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) c38325IHa).A02;
            itc3.A06 = c41731sB.A0A(iA05);
            c38325IHa.A02.set(0);
            c38325IHa.A01.A07 = c41731sB.A0A(AbstractC165617oR.A0D(c41703Jm6.A03).A05(z ? A0G : A0E, enumC45771zl));
            c38325IHa.A02.set(1);
            if (c2b8 == c2b82) {
                z2 = ((C41321rL) C273418w.A0D(c41703Jm6.A05)).A06();
            }
            ITC itc4 = c38325IHa.A01;
            itc4.A0H = z2;
            itc4.A03 = 268435459;
            String string = context.getResources().getString(C41321rL.A00((C41321rL) C273418w.A0D(c40678JNv.A00)).A0n() ? 2132032652 : 2132029776);
            C24750yX.A0F(string);
            c38325IHa.A01.A0D = string;
            c38325IHa.A02.set(4);
            c38325IHa.A01.A02 = migColorScheme.B7P();
            c38325IHa.A02.set(6);
            c38325IHa.A01.A01 = migColorScheme.B5o();
            c38325IHa.A02.set(5);
            c38325IHa.A01.A0C = Integer.valueOf(z ? migColorScheme.BCP() : migColorScheme.B7P());
            int iAWt = z ? migColorScheme.AWt() : migColorScheme.B7P();
            ITC itc5 = c38325IHa.A01;
            itc5.A04 = iAWt;
            itc5.A0J = c41703Jm6.A0B;
            if (c2b8 == c2b82) {
                z3 = ((C40501pk) C273418w.A0D(c41703Jm6.A02)).A08();
            }
            c38325IHa.A01.A0K = z3;
            c38325IHa.A01.A08 = c41731sB.A0A(AbstractC165617oR.A0D(c41703Jm6.A03).A05(A0F, enumC45771zl));
            c38325IHa.A02.set(8);
            boolean z4 = !((C40501pk) C273418w.A0D(c41703Jm6.A02)).A08() && ((C56522fu) C273418w.A0D(c41703Jm6.A04)).A02();
            ITC itc6 = c38325IHa.A01;
            itc6.A0L = z4;
            itc6.A0B = migColorScheme;
            c38325IHa.A02.set(2);
            c38325IHa.A2L(null);
            ITC itc7 = c38325IHa.A01;
            itc7.A0F = zA1a;
            itc7.A0G = z;
            int iB7V = migColorScheme.B7V();
            ITC itc8 = c38325IHa.A01;
            itc8.A05 = iB7V;
            itc8.A00 = 20.0f;
            if (zA1a) {
                LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(new HVA(migColorScheme.BHB(), AbstractC36863HeY.A00(0.0f)), new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC43351vP.A06(migColorScheme.BHB(), 209), migColorScheme.BHB()}));
                layerDrawableA0F.setLayerInset(0, 0, 0, 0, 0);
                layerDrawableA0F.setLayerInset(1, 0, 0, 0, 0);
                c38325IHa.A1Q(layerDrawableA0F);
            }
            AbstractC88894Cm.A05(c38325IHa.A02, c38325IHa.A03, 10);
            c38325IHa.A0D();
            lithoView.A10(c38325IHa.A01);
        }
    }

    public final void A01(FbUserSession fbUserSession, String str) throws Resources.NotFoundException {
        C24750yX.A0I(fbUserSession, str);
        View viewA00 = JD8.A00(((UniversalSearchView) this.A08.A01()).A00, "messenger_search_bar_tag");
        if (viewA00 != null) {
            viewA00.clearFocus();
            if (viewA00 instanceof SearchView) {
                SearchView searchView = (SearchView) viewA00;
                searchView.onSearchClicked();
                searchView.setQuery(str, false);
            }
        }
        this.A09 = str;
        A00(fbUserSession, this);
    }
}
