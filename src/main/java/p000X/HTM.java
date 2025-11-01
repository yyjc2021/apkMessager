package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.stickers.model.Sticker;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class HTM implements InterfaceC163967lM {
    public final C146296sL A00;
    public final HTL A01;
    public final C146286sK A02;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.6sL] */
    public HTM(int i) {
        HTL htlA0H = AbstractC22355AkG.A0H(145);
        this.A01 = htlA0H;
        this.A02 = (C146286sK) AbstractC272018e.A05(101273);
        this.A00 = new InterfaceC164747mh(htlA0H.A1R(i)) { // from class: X.6sL
            public final C6Hx A00;

            {
                this.A00 = c6Hx;
            }

            @Override // p000X.InterfaceC164747mh
            public void ARn() {
                C6Hx c6Hx = this.A00;
                Dialog dialog = c6Hx.A04;
                if (dialog == null || !dialog.isShowing()) {
                    return;
                }
                c6Hx.A03();
            }

            @Override // p000X.InterfaceC164747mh
            public void ARo(Context context, FbUserSession fbUserSession, Sticker sticker) {
                C41714JmK c41714JmKA04 = ((C143076mW) AbstractC272018e.A07(context, 49501)).A04(fbUserSession, sticker, new C82W(null, null, null, 255, 0, false, false, false, false, false));
                C6Hx c6Hx = this.A00;
                C6Hx.A00(context, c41714JmKA04.A00, c41714JmKA04.A01, c6Hx);
            }

            @Override // p000X.InterfaceC164747mh
            public void Cwa(int i2) {
                this.A00.A01 = i2;
            }

            @Override // p000X.InterfaceC164747mh
            public void CyT() {
                this.A00.A02 = 48;
            }

            @Override // p000X.InterfaceC164747mh
            public void D6q() {
                this.A00.A00 = 0.0f;
            }

            @Override // p000X.InterfaceC164747mh
            public void D6s() {
                this.A00.A03 = MapboxConstants.ANIMATION_DURATION_SHORT;
            }
        };
    }

    public static void A00(AbstractCollection abstractCollection, C2CD[] c2cdArr, int i) {
        C2CD c2cd = c2cdArr[i];
        C24750yX.A0F(c2cd);
        C24750yX.A0G(c2cd, 0);
        InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(c2cd.A05, null);
        if (interfaceC162197iLA01 != null) {
            abstractCollection.add(interfaceC162197iLA01);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.AbstractCollection, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    @Override // p000X.InterfaceC163967lM
    public C1GB AKa(Drawable drawable, Uri uri, CallerContext callerContext, C41681s6 c41681s6, C89744Gn c89744Gn, C89744Gn c89744Gn2, C89744Gn c89744Gn3, C89744Gn c89744Gn4, Sticker sticker, CKJ ckj, CharSequence charSequence, int i, int i2, boolean z) {
        ?? A0y;
        InterfaceC162197iL interfaceC162197iLA0T;
        C24750yX.A0G(callerContext, 8);
        Context contextA00 = C41681s6.A00(c41681s6);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 49501);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A07(drawable);
        c53gA0E.A01(InterfaceC84623wX.A05);
        C2CD c2cdA00 = C2CD.A00(uri);
        if (c2cdA00 == null || (interfaceC162197iLA0T = AbstractC36436HSr.A0T(c2cdA00.A05)) == null) {
            c271918dA0J.get();
            if (C143076mW.A03(sticker) && z) {
                C2CD[] c2cdArrA05 = ((C143076mW) c271918dA0J.get()).A05(AbstractC93764aE.A08(contextA00), sticker);
                A0y = AbstractC22356AkH.A0y(c2cdArrA05);
                int length = c2cdArrA05.length;
                for (int i3 = 0; i3 < length; i3++) {
                    A00(A0y, c2cdArrA05, i3);
                }
                if (!A0y.isEmpty()) {
                    c53gA0E.A0J = true;
                }
                if (A0y.isEmpty()) {
                    C18960nH.A0E("StickerComponentSpec", "Fail to find animated image resources");
                    C2CD[] c2cdArrA08 = ((C143076mW) c271918dA0J.get()).A08(sticker);
                    A0y = AbstractC22356AkH.A0y(c2cdArrA08);
                    int length2 = c2cdArrA08.length;
                    for (int i4 = 0; i4 < length2; i4++) {
                        A00(A0y, c2cdArrA08, i4);
                    }
                }
            } else {
                C2CD[] c2cdArrA082 = ((C143076mW) c271918dA0J.get()).A08(sticker);
                A0y = AbstractC22356AkH.A0y(c2cdArrA082);
                int length3 = c2cdArrA082.length;
                for (int i5 = 0; i5 < length3; i5++) {
                    A00(A0y, c2cdArrA082, i5);
                }
            }
        } else {
            c53gA0E.A0J = true;
            A0y = C24750yX.A07(interfaceC162197iLA0T);
        }
        boolean zIsEmpty = A0y.isEmpty();
        List listA07 = A0y;
        if (zIsEmpty) {
            C18960nH.A0E("StickerComponentSpec", "Fail to find valid image resources");
            listA07 = C24750yX.A07(C5LL.A02);
        }
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2L(charSequence);
        InterfaceC162197iL[] interfaceC162197iLArr = (InterfaceC162197iL[]) listA07.toArray(new InterfaceC162197iL[0]);
        InterfaceC162197iL[] interfaceC162197iLArr2 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr, interfaceC162197iLArr.length);
        C24750yX.A0G(interfaceC162197iLArr2, 0);
        c53eA06.A2S(new AnonymousClass541(interfaceC162197iLArr2));
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T(callerContext);
        c53eA06.A1O(i);
        c53eA06.A21(AnonymousClass277.HORIZONTAL, i2);
        c53eA06.A1a(c89744Gn);
        c53eA06.A1g(c89744Gn2);
        c53eA06.A1i(c89744Gn3);
        c53eA06.A1d(c89744Gn4);
        return AbstractC165617oR.A0E(c53eA06);
    }

    @Override // p000X.InterfaceC163967lM
    public InterfaceC164747mh B74(Sticker sticker, boolean z) {
        return this.A00;
    }
}
