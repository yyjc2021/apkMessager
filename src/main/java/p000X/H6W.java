package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6W implements C2YB {
    public Context A00;
    public ThreadKey A01;
    public MigColorScheme A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    @Override // p000X.C2YB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        InterfaceC163557ke interfaceC163557keA00;
        InterfaceC165347no interfaceC165347no;
        GL2 gl2;
        GL2 gl22;
        GL2 gl23;
        CharSequence charSequence;
        C5D0 c5d0A00;
        C5D0 c5d0;
        InterfaceC165347no interfaceC165347noA00;
        C5C5 c5c5;
        Uri uri;
        GL2 gl24;
        C31787EtN c31787EtN = (C31787EtN) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c31787EtN);
        HO0 ho0 = c31787EtN.A00;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        if (ho0 instanceof C35533Gtw) {
            Context context = this.A00;
            C35533Gtw c35533Gtw = (C35533Gtw) ho0;
            ThreadKey threadKey = this.A01;
            MigColorScheme migColorScheme = this.A02;
            C24750yX.A0G(fbUserSessionA0G, 0);
            AbstractC93764aE.A0j(zA0Q ? 1 : 0, context, c35533Gtw, threadKey);
            C24750yX.A0G(migColorScheme, 5);
            CJ8 cj8 = c35533Gtw.A09;
            if (cj8 == null) {
                cj8 = CJ8.REGULAR;
            }
            boolean z = c35533Gtw.A0D;
            CharSequence charSequence2 = c35533Gtw.A0C;
            InterfaceC162287iU interfaceC162287iUA00 = z ? AbstractC113435Tt.A00(charSequence2) : AbstractC1083856y.A00(charSequence2);
            if (interfaceC162287iUA00 == null) {
                throw AnonymousClass001.A0O();
            }
            CharSequence charSequence3 = c35533Gtw.A0B;
            AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(charSequence3);
            C35586Gun c35586Gun = c35533Gtw.A01 == null ? null : new C35586Gun(2, context, fbUserSessionA0G, threadKey, c35533Gtw);
            HPY hpy = c35533Gtw.A08;
            Integer num = C0RG.A00;
            LinkedList linkedListA11 = C18N.A11();
            LightColorScheme.A00();
            long j = c35533Gtw.A00;
            GCN gcn = c35533Gtw.A07;
            if (gcn == null || (uri = gcn.A01) == null || !((gl24 = c35533Gtw.A05) == null || gl24.A01 == null)) {
                C32963Fg7 c32963Fg7 = c35533Gtw.A03;
                if (c32963Fg7 == null || !((gl22 = c35533Gtw.A05) == null || gl22.A00 == null)) {
                    GCM gcm = c35533Gtw.A04;
                    if (gcm == null || !((gl2 = c35533Gtw.A05) == null || gl2.A02 == null)) {
                        interfaceC165347no = null;
                        GCZ gcz = c35533Gtw.A06;
                        if (gcz != null) {
                            String str = gcz.A02;
                            C24750yX.A0C(str);
                            interfaceC165347noA00 = AbstractC157487a7.A00(gcz.A00, migColorScheme, str, gcz.A01, str);
                        }
                        gl23 = c35533Gtw.A05;
                        C5D0 c5d02 = null;
                        if (gl23 != null) {
                            Uri uri2 = gl23.A01;
                            if (uri2 != null) {
                                Drawable drawable = gl23.A00;
                                boolean zA1X = AbstractC22359AkK.A1X(gl23.A04);
                                C5CX c5cx = new C5CX();
                                c5cx.A01 = uri2;
                                c5cx.A00 = drawable;
                                c5cx.A03 = zA1X;
                                c5cx.A02 = "";
                                c5d0 = c5cx;
                            } else {
                                Drawable drawable2 = gl23.A00;
                                if (drawable2 != null) {
                                    C5D4 c5d4 = new C5D4();
                                    c5d4.A01 = drawable2;
                                    c5d4.A00 = 1.0f;
                                    c5d4.A02 = "";
                                    c5d0 = c5d4;
                                } else {
                                    EnumC34131dQ enumC34131dQ = gl23.A02;
                                    if (enumC34131dQ != null) {
                                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                        EnumC45781zm enumC45781zm = gl23.A03;
                                        int iCsG = enumC45781zm != null ? migColorScheme.CsG(enumC45781zm) : migColorScheme.B7P();
                                        Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, iCsG);
                                        C24750yX.A0F(drawableA0A);
                                        c5d0A00 = C158027b5.A00(drawableA0A, "", iCsG, 0);
                                        c5d02 = c5d0A00;
                                    }
                                }
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c5d0A00 = c5d0;
                            c5d02 = c5d0A00;
                        }
                        boolean zA04 = c35533Gtw.A04();
                        charSequence = c35533Gtw.A0A;
                        CharSequence charSequenceA0e = charSequence;
                        if (charSequence == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append((Object) charSequence2);
                            sbA0k.append(' ');
                            String strValueOf = String.valueOf(charSequence3);
                            if (strValueOf == null) {
                                strValueOf = "";
                            }
                            charSequenceA0e = AnonymousClass001.A0e(strValueOf, sbA0k);
                        }
                        if (c35586Gun != null) {
                            CharSequence charSequenceA0e2 = charSequence;
                            if (charSequence == null) {
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append((Object) charSequence2);
                                sbA0k2.append(' ');
                                String strValueOf2 = String.valueOf(charSequence3);
                                if (strValueOf2 == null) {
                                    strValueOf2 = "";
                                }
                                charSequenceA0e2 = AnonymousClass001.A0e(strValueOf2, sbA0k2);
                            }
                            linkedListA11.add(new C57A(null, c35586Gun, null, charSequenceA0e2, null, "android.widget.Button", 0, false, false));
                        }
                        if (hpy != null) {
                            linkedListA11.add(new C5E8(hpy));
                        }
                        interfaceC163557keA00 = AnonymousClass575.A00(new C1086658n(interfaceC162287iUA00, anonymousClass571A00, c5d02, interfaceC165347no, cj8, migColorScheme, charSequenceA0e, num, j, zA04), linkedListA11);
                    } else {
                        EnumC34141dR enumC34141dR = gcm.A00;
                        C24750yX.A0C(enumC34141dR);
                        interfaceC165347noA00 = new AnonymousClass576(enumC34141dR, C2JK.SIZE_32, gcm.A01, new Gw9(2, context, fbUserSessionA0G, threadKey, c35533Gtw), migColorScheme, C0RG.A0N, charSequence2.toString(), 4, zA0Q);
                    }
                    interfaceC165347no = interfaceC165347noA00;
                    gl23 = c35533Gtw.A05;
                    C5D0 c5d022 = null;
                    if (gl23 != null) {
                    }
                    boolean zA042 = c35533Gtw.A04();
                    charSequence = c35533Gtw.A0A;
                    CharSequence charSequenceA0e3 = charSequence;
                    if (charSequence == null) {
                    }
                    if (c35586Gun != null) {
                    }
                    if (hpy != null) {
                    }
                    interfaceC163557keA00 = AnonymousClass575.A00(new C1086658n(interfaceC162287iUA00, anonymousClass571A00, c5d022, interfaceC165347no, cj8, migColorScheme, charSequenceA0e3, num, j, zA042), linkedListA11);
                } else {
                    Drawable drawable3 = c32963Fg7.A00;
                    C5C5 c5c52 = new C5C5();
                    c5c52.A00 = drawable3;
                    c5c5 = c5c52;
                }
            } else {
                Drawable drawable4 = gcn.A00;
                C5C7 c5c7 = new C5C7();
                c5c7.A01 = uri;
                c5c7.A00 = drawable4;
                c5c5 = c5c7;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC165347noA00 = c5c5;
            interfaceC165347no = interfaceC165347noA00;
            gl23 = c35533Gtw.A05;
            C5D0 c5d0222 = null;
            if (gl23 != null) {
            }
            boolean zA0422 = c35533Gtw.A04();
            charSequence = c35533Gtw.A0A;
            CharSequence charSequenceA0e32 = charSequence;
            if (charSequence == null) {
            }
            if (c35586Gun != null) {
            }
            if (hpy != null) {
            }
            interfaceC163557keA00 = AnonymousClass575.A00(new C1086658n(interfaceC162287iUA00, anonymousClass571A00, c5d0222, interfaceC165347no, cj8, migColorScheme, charSequenceA0e32, num, j, zA0422), linkedListA11);
        } else {
            if (!(ho0 instanceof C35532Gtv)) {
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(ho0, "Unknown type ", AnonymousClass001.A0k()));
            }
            interfaceC163557keA00 = ((C35532Gtv) ho0).A00;
        }
        C24750yX.A0C(interfaceC163557keA00);
        return AbstractC22359AkK.A0R(c41681s6, interfaceC163557keA00);
    }
}
