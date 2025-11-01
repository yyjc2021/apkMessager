package p000X;

import android.net.Uri;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DjX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28957DjX implements InterfaceC17470kT {
    public final /* synthetic */ AiBotImmersivePreviewTabViewModel A00;
    public final /* synthetic */ boolean A01;

    public C28957DjX(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, boolean z) {
        this.A00 = aiBotImmersivePreviewTabViewModel;
        this.A01 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object value;
        InterfaceC60214UDw interfaceC60214UDwA01;
        String str;
        E6D e6d;
        int i;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        BTP btp = (BTP) obj;
        C0WC c0wc = this.A00.A0C;
        boolean z4 = this.A01;
        do {
            value = c0wc.getValue();
            BST bst = (BST) value;
            List<C23924BRb> list = (List) btp.A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (C23924BRb c23924BRb : list) {
                if (c23924BRb.A0a) {
                    z3 = z4;
                }
                ThreadKey threadKey = c23924BRb.A0B;
                String str2 = c23924BRb.A0I;
                String str3 = c23924BRb.A0D;
                Uri uri = c23924BRb.A05;
                Uri uri2 = c23924BRb.A03;
                Uri uri3 = c23924BRb.A02;
                String str4 = c23924BRb.A0H;
                String str5 = c23924BRb.A0K;
                int i3 = c23924BRb.A01;
                boolean z5 = c23924BRb.A0d;
                boolean z6 = c23924BRb.A0Z;
                BTM btm = c23924BRb.A0A;
                String str6 = c23924BRb.A0L;
                EnumC25989CMj enumC25989CMj = c23924BRb.A08;
                String str7 = c23924BRb.A0E;
                String str8 = c23924BRb.A0J;
                String str9 = c23924BRb.A0P;
                String str10 = c23924BRb.A0Q;
                String str11 = c23924BRb.A0R;
                String str12 = c23924BRb.A0F;
                String str13 = c23924BRb.A0G;
                String str14 = c23924BRb.A0M;
                String str15 = c23924BRb.A0N;
                String str16 = c23924BRb.A0O;
                boolean z7 = c23924BRb.A0f;
                boolean z8 = c23924BRb.A0e;
                List list2 = c23924BRb.A0T;
                int i4 = c23924BRb.A00;
                List list3 = c23924BRb.A0S;
                Map map = c23924BRb.A0U;
                EnumC25990CMk enumC25990CMk = c23924BRb.A09;
                EnumC25983CMd enumC25983CMd = c23924BRb.A07;
                boolean z9 = c23924BRb.A0b;
                Uri uri4 = c23924BRb.A06;
                Uri uri5 = c23924BRb.A04;
                C03R c03r = c23924BRb.A0W;
                C03R c03r2 = c23924BRb.A0V;
                Integer num = c23924BRb.A0C;
                boolean z10 = c23924BRb.A0Y;
                boolean z11 = c23924BRb.A0c;
                boolean z12 = c23924BRb.A0X;
                C24750yX.A0G(threadKey, 0);
                AbstractC22363AkO.A1W(str4, btm, list2, list3, map);
                C23924BRb c23924BRb2 = new C23924BRb(uri, uri2, uri3, uri4, uri5, enumC25983CMd, enumC25989CMj, enumC25990CMk, btm, threadKey, num, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, list2, list3, map, c03r, c03r2, i3, i4, z5, z6, z7, z8, z3, z9, z10, z11, z12);
                if (threadKey.A14()) {
                    uri = str8;
                }
                String string = null;
                if (uri4 == null || str11 == null || str11.length() == 0) {
                    if (uri != null) {
                    }
                    C41769JnE c41769JnE = new C41769JnE(string, null, str11, str10, false, false, AnonymousClass001.A1S(str3), false);
                    String strA15 = AbstractC93734aB.A15(threadKey);
                    C0G c0g = new C0G();
                    ((AbstractC26073CQq) c0g).A00 = strA15;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c0g.A00 = c23924BRb2;
                    c0g.A01 = c41769JnE;
                    c0g.A02 = strA15;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c0g);
                } else {
                    uri = uri4;
                }
                string = uri.toString();
                C41769JnE c41769JnE2 = new C41769JnE(string, null, str11, str10, false, false, AnonymousClass001.A1S(str3), false);
                String strA152 = AbstractC93734aB.A15(threadKey);
                C0G c0g2 = new C0G();
                ((AbstractC26073CQq) c0g2).A00 = strA152;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0g2.A00 = c23924BRb2;
                c0g2.A01 = c41769JnE2;
                c0g2.A02 = strA152;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(c0g2);
            }
            interfaceC60214UDwA01 = TSj.A01(arrayListA1R);
            str = btp.A02;
            if (str != null || (btp.A01 instanceof DKE)) {
                String strA0i = C18P.A0i();
                C0F c0f = new C0F();
                ((AbstractC26073CQq) c0f).A00 = strA0i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0f.A00 = strA0i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC60214UDwA01 = interfaceC60214UDwA01.A4t(c0f);
            }
            e6d = (E6D) btp.A01;
            i = bst.A00;
            z = bst.A05;
            i2 = bst.A01;
            z2 = bst.A06;
            C24750yX.A0I(e6d, interfaceC60214UDwA01);
        } while (!c0wc.AH4(value, new BST(e6d, str, interfaceC60214UDwA01, i, i2, z, z2)));
        return C0Es.A00;
    }
}
