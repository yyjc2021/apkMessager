package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.stickers.store.StickerStoreActivity;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxg */
/* loaded from: classes6.dex */
public final class C29747Dxg extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1547$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29747Dxg(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        super(1);
        this.f1547$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A09 = obj3;
        this.A08 = obj4;
        this.A01 = obj5;
        this.A02 = obj6;
        this.A05 = obj7;
        this.A06 = obj8;
        this.A04 = obj9;
        this.A07 = obj10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC146526si c147616uX;
        C25843CGl c25843CGl;
        C147676ud c147676ud;
        MessengerExternalMediaResource messengerExternalMediaResource;
        switch (this.f1547$t) {
            case 0:
                C147526uN c147526uN = new C147526uN();
                final AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A09;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                c147526uN.A02(abstractC22421AlL.A03);
                c147526uN.A03 = StickerStoreActivity.class;
                c147526uN.A01((Bundle) this.A06);
                C147476uI c147476uIA00 = ((C147476uI) obj).A00(c147526uN.A00());
                EC8 ec8 = (EC8) this.A01;
                Object obj2 = ec8;
                if (ec8 != null) {
                    c147476uIA00.A0H = ec8;
                    FbUserSession fbUserSession = abstractC22421AlL.A04;
                    c147476uIA00.A01(fbUserSession);
                    EC8 ec82 = (EC8) AbstractC165607oQ.A14(this.A02);
                    obj2 = ec82;
                    if (ec82 != null) {
                        c147476uIA00.A0I = ec82;
                        c147476uIA00.A0C = new C147576uT(fbUserSession, (BlueServiceOperationFactory) AbstractC165617oR.A0o(this.A00), EnumC147146tj.A07);
                        if (AbstractC22421AlL.A09(abstractC22421AlL)) {
                            c147616uX = new C147616uX((C147596uV) AbstractC165617oR.A0o(this.A07));
                        } else {
                            c147616uX = InterfaceC146526si.A01;
                            C24750yX.A0K(c147616uX, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<com.facebook.stickers.model.StickerTagsResult>");
                        }
                        c147476uIA00.A0D = c147616uX;
                        c147476uIA00.A0E = new C147626uY(fbUserSession, (C125375vG) AbstractC165617oR.A0o(this.A08));
                        InterfaceC146526si interfaceC146526si = InterfaceC146526si.A01;
                        C24750yX.A0K(interfaceC146526si, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<kotlin.collections.List<kotlin.String>>");
                        c147476uIA00.A02(interfaceC146526si);
                        if (!AbstractC22421AlL.A07(abstractC22421AlL) || AbstractC22421AlL.A07(abstractC22421AlL)) {
                            c25843CGl = null;
                        } else {
                            boolean zA1X = C18N.A1X(abstractC22421AlL.A0Q(), 36321456090793581L);
                            C25838CGg c25838CGg = new C25838CGg();
                            new C22373AkZ(AbstractC93724aA.A00(982), 35).invoke(c25838CGg);
                            int i = C01903.ic_avatar_glyph;
                            if (zA1X) {
                                i = C01892.facebook_color_icons_2_0_app_facebook_avatars_face_36;
                            }
                            new C22397Akx(i, 22).invoke(c25838CGg);
                            new C22397Akx(2132019010, 20).invoke(c25838CGg);
                            c25843CGl = new C25843CGl(c25838CGg);
                        }
                        c147476uIA00.A0A = c25843CGl;
                        boolean z = abstractC22421AlL.A1B;
                        if (z) {
                            Context context = abstractC22421AlL.A00;
                            int iA04 = abstractC22421AlL.A0C().A04(EnumC34131dQ.A1B);
                            C147636uZ c147636uZ = new C147636uZ();
                            new C22373AkZ(AbstractC93724aA.A00(340), 35).invoke(c147636uZ);
                            new C22397Akx(iA04, 22).invoke(c147636uZ);
                            new C22405Al5(EnumC78663l7.A0C, 28).invoke(c147636uZ);
                            EnumC41571rt enumC41571rt = EnumC41571rt.A2G;
                            C41611rx c41611rx = C41601rw.A02;
                            new C22397Akx(c41611rx.A03(context, enumC41571rt), 21).invoke(c147636uZ);
                            new C22397Akx(c41611rx.A03(context, EnumC41571rt.A1U), 23).invoke(c147636uZ);
                            new C22397Akx(2132033437, 20).invoke(c147636uZ);
                            new C22405Al5(AnonymousClass001.A0t(), 29).invoke(c147636uZ);
                            c147676ud = new C147676ud(c147636uZ);
                        } else {
                            c147676ud = null;
                        }
                        c147476uIA00.A0B = c147676ud;
                        InterfaceC146526si interfaceC146526siA0Y = abstractC22421AlL.A0Y();
                        obj2 = interfaceC146526siA0Y;
                        if (interfaceC146526siA0Y != null) {
                            c147476uIA00.A0F = interfaceC146526siA0Y;
                            c147476uIA00.A0K = z ? new C147696uf(abstractC22421AlL.A00) : null;
                            c147476uIA00.A03 = abstractC22421AlL.A0K();
                            c147476uIA00.A0J = new InterfaceC163137jx() { // from class: X.6uh
                                @Override // p000X.InterfaceC163137jx
                                public final LifecycleOwner BjK() {
                                    AbstractC22421AlL abstractC22421AlL2 = abstractC22421AlL;
                                    ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                                    Fragment fragment = abstractC22421AlL2.A03;
                                    if (fragment.mView == null) {
                                        return null;
                                    }
                                    C0AC c0ac = fragment.mViewLifecycleOwner;
                                    return c0ac != null ? c0ac : fragment.getViewLifecycleOwner();
                                }
                            };
                            boolean z2 = abstractC22421AlL.A1C;
                            Object objValueOf = Boolean.valueOf(z2);
                            obj2 = objValueOf;
                            if (objValueOf != null) {
                                c147476uIA00.A0O = z2;
                                c147476uIA00.A08 = (C146616sr) C273418w.A0D(abstractC22421AlL.A0A);
                                boolean z3 = !AbstractC22421AlL.A09(abstractC22421AlL);
                                Object objValueOf2 = Boolean.valueOf(z3);
                                obj2 = objValueOf2;
                                if (objValueOf2 != null) {
                                    c147476uIA00.A0M = z3;
                                    InterfaceC163957lL interfaceC163957lL = (InterfaceC163957lL) C18N.A0q((C0K4) this.A05);
                                    obj2 = interfaceC163957lL;
                                    if (interfaceC163957lL != null) {
                                        c147476uIA00.A09 = interfaceC163957lL;
                                        c147476uIA00.A06 = abstractC22421AlL.A0i;
                                        C113775Vj c113775Vj = (C113775Vj) this.A04;
                                        ThreadKey threadKey = abstractC22421AlL.A0a;
                                        int iA00 = c113775Vj.A00(threadKey, false);
                                        Object objValueOf3 = Integer.valueOf(iA00);
                                        obj2 = objValueOf3;
                                        if (objValueOf3 != null) {
                                            c147476uIA00.A00 = iA00;
                                            boolean zA0l = abstractC22421AlL.A0l();
                                            Object objValueOf4 = Boolean.valueOf(zA0l);
                                            obj2 = objValueOf4;
                                            if (objValueOf4 != null) {
                                                c147476uIA00.A0N = zA0l;
                                                c147476uIA00.A04 = abstractC22421AlL.A0P();
                                                c147476uIA00.A02 = threadKey;
                                                c147476uIA00.A07 = (C5QW) AbstractC165617oR.A0o(this.A03);
                                                boolean z4 = abstractC22421AlL.A1E;
                                                Object objValueOf5 = Boolean.valueOf(z4);
                                                obj2 = objValueOf5;
                                                if (objValueOf5 != null) {
                                                    c147476uIA00.A0P = z4;
                                                    c147476uIA00.A0L = AbstractC93744aC.A0j();
                                                    return new C147756ul(c147476uIA00);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Preconditions.checkNotNull(obj2);
                throw C0RU.createAndThrow();
            case 1:
                ((C2JG) this.A00).A03(Float.valueOf(C18N.A00(obj)));
                ((C2JG) this.A03).A03(Float.valueOf(48.0f));
                C25106BqZ.A05((C45441zC) this.A01, (C45441zC) this.A05, (C45441zC) this.A06, (C1075453g) this.A02, (C1075453g) this.A04, (C2H4) this.A08, 700L, 700L);
                AbstractC22352AkD.A1T(this.A07);
                return C0Es.A00;
            default:
                InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) this.A06;
                Object obj3 = this.A07;
                C41681s6 c41681s6 = (C41681s6) this.A00;
                InterfaceC22548AnS interfaceC22548AnS = (InterfaceC22548AnS) this.A08;
                EAP eap = (EAP) this.A05;
                Object obj4 = this.A02;
                View view = (View) this.A09;
                Fragment fragment = (Fragment) this.A04;
                Object obj5 = this.A01;
                Object obj6 = this.A03;
                boolean z5 = false;
                if (fragment != null && !eap.BaG() && (interfaceC30059E6w instanceof MessengerExternalMediaResource) && (messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w) != null) {
                    eap.BdH(C41681s6.A00(c41681s6), AbstractC22355AkG.A0C(fragment), interfaceC22548AnS, new DYX(view), messengerExternalMediaResource, new C22534AnD(27, obj5, obj4, interfaceC30059E6w, obj3, obj6));
                    z5 = true;
                }
                return Boolean.valueOf(z5);
        }
    }
}
