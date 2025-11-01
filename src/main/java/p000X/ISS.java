package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ISS extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C118265hN A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40968JZx A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44561Kyh A04;

    public ISS() {
        super("P2pPaymentBubbleViewV2Component");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0106  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0q;
        String string;
        ImmutableList immutableList;
        FbUserSession fbUserSession = this.A00;
        C40968JZx c40968JZx = this.A03;
        InterfaceC44561Kyh interfaceC44561Kyh = this.A04;
        MigColorScheme migColorScheme = this.A02;
        C118265hN c118265hN = this.A01;
        C182898j8 c182898j8 = (C182898j8) AbstractC272018e.A05(68409);
        C1D3 c1d3A0J = AbstractC36440HSv.A0J();
        C38667IUi c38667IUi = new C38667IUi();
        IIL iil = new IIL(c38667IUi, c41681s6, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "locales", "viewModel"};
        iil.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        iil.A02 = bitSetA1D;
        iil.A01 = c38667IUi;
        iil.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38667IUi.A00 = fbUserSession;
        bitSetA1D.set(1);
        c38667IUi.A01 = c1d3A0J;
        bitSetA1D.set(2);
        c38667IUi.A02 = migColorScheme;
        bitSetA1D.set(0);
        c38667IUi.A03 = c40968JZx;
        AbstractC93744aC.A1G(iil, bitSetA1D, strArr, 3, 4);
        C38667IUi c38667IUi2 = iil.A01;
        boolean zBooleanValue = c40968JZx.A08.booleanValue();
        String strA0i = null;
        if (zBooleanValue || c118265hN == null) {
            strA0q = null;
            if (!zBooleanValue) {
                if (c118265hN == null) {
                    strA0i = c40968JZx.A0A;
                }
                if (strA0q == null || strA0i != null) {
                    Uri uri = c40968JZx.A00;
                    string = (uri == null && !uri.toString().isEmpty() && C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c182898j8.A00), 36312651411232123L)) ? uri.toString() : "ls://circleicon?icon=currency-usd&iconColor=staticwhite&circleColor=green";
                }
                AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
                anonymousClass837A05.A2R(migColorScheme);
                anonymousClass837A05.A2Q(c38667IUi2);
                AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
                anonymousClass835.A0S = string;
                anonymousClass835.A0H = AnonymousClass833.A00(new C21256AEl(interfaceC44561Kyh, 1));
                Context context = c41681s6.A0C;
                ImmutableList.Builder builder = ImmutableList.builder();
                immutableList = c40968JZx.A05;
                if (immutableList.isEmpty()) {
                    String str = c40968JZx.A0C;
                    if (!TextUtils.isEmpty(str)) {
                        builder.add((Object) AnonymousClass833.A01(new C21256AEl(interfaceC44561Kyh, 2), str));
                    }
                    String str2 = c40968JZx.A0D;
                    if (!TextUtils.isEmpty(str2)) {
                        builder.add((Object) AnonymousClass833.A01(new C21256AEl(interfaceC44561Kyh, 3), str2));
                    }
                } else {
                    Iterator it = AbstractC29301Ir.A05(immutableList).iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        String strA0q2 = ht4A0V.A0q();
                        if (!TextUtils.isEmpty(strA0q2)) {
                            builder.add((Object) AnonymousClass833.A01(new C21260AEp(0, context, ht4A0V, c40968JZx, interfaceC44561Kyh), strA0q2));
                        }
                    }
                }
                anonymousClass835.A0V = builder.build();
                anonymousClass835.A0O = strA0i;
                anonymousClass835.A0P = strA0q;
                return anonymousClass837A05.A2N();
            }
            string = null;
            AnonymousClass837 anonymousClass837A052 = AnonymousClass835.A05(c41681s6);
            anonymousClass837A052.A2R(migColorScheme);
            anonymousClass837A052.A2Q(c38667IUi2);
            AnonymousClass835 anonymousClass8352 = anonymousClass837A052.A01;
            anonymousClass8352.A0S = string;
            anonymousClass8352.A0H = AnonymousClass833.A00(new C21256AEl(interfaceC44561Kyh, 1));
            Context context2 = c41681s6.A0C;
            ImmutableList.Builder builder2 = ImmutableList.builder();
            immutableList = c40968JZx.A05;
            if (immutableList.isEmpty()) {
            }
            anonymousClass8352.A0V = builder2.build();
            anonymousClass8352.A0O = strA0i;
            anonymousClass8352.A0P = strA0q;
            return anonymousClass837A052.A2N();
        }
        strA0q = c118265hN.A0q();
        strA0i = c118265hN.A0i();
        if (strA0q == null) {
        }
        Uri uri2 = c40968JZx.A00;
        if (uri2 == null) {
        }
        AnonymousClass837 anonymousClass837A0522 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A0522.A2R(migColorScheme);
        anonymousClass837A0522.A2Q(c38667IUi2);
        AnonymousClass835 anonymousClass83522 = anonymousClass837A0522.A01;
        anonymousClass83522.A0S = string;
        anonymousClass83522.A0H = AnonymousClass833.A00(new C21256AEl(interfaceC44561Kyh, 1));
        Context context22 = c41681s6.A0C;
        ImmutableList.Builder builder22 = ImmutableList.builder();
        immutableList = c40968JZx.A05;
        if (immutableList.isEmpty()) {
        }
        anonymousClass83522.A0V = builder22.build();
        anonymousClass83522.A0O = strA0i;
        anonymousClass83522.A0P = strA0q;
        return anonymousClass837A0522.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A04, this.A03, this.A01};
    }
}
