package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.8kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183728kj extends AbstractC63432tz {
    public static final InterfaceC21981Ade A04 = C183738kk.A00;
    public static final InterfaceC22326Ajn A05 = new C183748kl();
    public static final InterfaceC22117Afz A06 = new InterfaceC22117Afz() { // from class: X.8km
        @Override // p000X.InterfaceC22117Afz
        public void CJp(ImageAttachmentData imageAttachmentData, C181488gO c181488gO) {
        }

        @Override // p000X.InterfaceC22117Afz
        public void D5N(InterfaceC187048r6 interfaceC187048r6) {
        }
    };

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30123E9j A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A03;

    public C183728kj() {
        super("M4MessageReplyComponent");
    }

    public static C89744Gn A05(C41681s6 c41681s6) {
        return c41681s6.A06(C1GE.A03, C183728kj.class, "M4MessageReplyComponent", null, 630544312);
    }

    public static final C9LM A06(C1GB c1gb, InterfaceC187048r6 interfaceC187048r6, boolean z) {
        C29Y c29y = C29X.A02;
        C24750yX.A0G(c29y, 5);
        C9LM c9lm = new C9LM();
        c9lm.A00 = c1gb;
        c9lm.A02 = interfaceC187048r6;
        c9lm.A03 = z;
        c9lm.A04 = false;
        c9lm.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lm;
    }

    public static final C8W6 A07(FbUserSession fbUserSession, C41681s6 c41681s6, ImageAttachmentData imageAttachmentData, InterfaceC187048r6 interfaceC187048r6, C8W1 c8w1, C8W9 c8w9, C181488gO c181488gO) {
        int iMax;
        int i;
        Message message = c181488gO.A03;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            throw new IllegalStateException("Required value was null.");
        }
        AbstractC201269gn abstractC201269gn = message.A2I ? (AbstractC201269gn) AbstractC272018e.A05(68161) : null;
        boolean z = message.A1k != null;
        int i2 = 154;
        if (z) {
            C272118f.A01(67424);
            iMax = imageAttachmentData.A02;
            i2 = iMax;
        } else {
            iMax = (message.A1Y == null || (i = imageAttachmentData.A03) <= 0) ? 97 : (int) Math.max(97.0d, 154.0f * (imageAttachmentData.A02 / i));
        }
        C8W7 c8w7 = new C8W7(c41681s6, new C8W6());
        c8w7.A2P(fbUserSession);
        c8w7.A2T(c181488gO);
        c8w7.A0U(z ? 1.0f : 0.6f);
        c8w7.A2S(threadKey);
        c8w7.A2Q(imageAttachmentData);
        c8w7.A2R(interfaceC187048r6);
        c8w7.A1l(c41681s6.A06(C1GE.A03, C183728kj.class, "M4MessageReplyComponent", null, 1305730788));
        c8w7.A1a(A05(c41681s6));
        C127185yz c127185yzA00 = c8w9.A00(c181488gO, true);
        C8W6 c8w6 = c8w7.A01;
        c8w6.A04 = c127185yzA00;
        c8w7.A17(2132025864);
        c8w6.A0H = !z;
        c8w7.A0c(iMax);
        c8w7.A0e(i2);
        c8w6.A0A = abstractC201269gn;
        if (c8w1 != null) {
            c8w6.A0C = c8w1;
        }
        return c8w7.A2N();
    }

    public static final C94x A08(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C8Z1 c8z1, C8W1 c8w1, C181488gO c181488gO) {
        MessageRepliedTo messageRepliedTo = c181488gO.A03.A0G;
        if (messageRepliedTo == null) {
            throw AnonymousClass001.A0O();
        }
        C1923594y c1923594y = new C1923594y(c41681s6, new C94x());
        C94x c94x = c1923594y.A01;
        c94x.A00 = fbUserSession;
        BitSet bitSet = c1923594y.A02;
        bitSet.set(0);
        c94x.A07 = c181488gO;
        bitSet.set(3);
        c1923594y.A0U(0.6f);
        c94x.A01 = interfaceC187048r6;
        bitSet.set(6);
        c94x.A02 = A05;
        bitSet.set(4);
        c94x.A03 = A06;
        bitSet.set(5);
        c1923594y.A1a(A05(c41681s6));
        c94x.A09 = false;
        bitSet.set(2);
        c94x.A08 = false;
        bitSet.set(1);
        c94x.A06 = new AE7(messageRepliedTo, c8z1);
        c94x.A0A = false;
        c1923594y.A0c(97.0f);
        c1923594y.A0e(154.0f);
        c94x.A0B = true;
        if (c8w1 != null) {
            c94x.A05 = c8w1;
        }
        AbstractC165627oS.A1F(c1923594y, bitSet, c1923594y.A03, 7);
        C94x c94x2 = c1923594y.A01;
        C24750yX.A0F(c94x2);
        return c94x2;
    }

    public static final C178458aD A09(C181488gO c181488gO, boolean z) {
        ThreadKey threadKey = c181488gO.A03.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        return new C178458aD(threadKey, num, 0, false, c181488gO.A0a, false, false, false, false, true, false, false, false, false, false, z, false, false, false, false);
    }

    public static final C178428aA A0A(FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, C45761zk c45761zk, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C178458aD c178458aD, String str) {
        Drawable drawableA0A = c45761zk.A0A(enumC34131dQ, interfaceC187048r6.B0P().BCT());
        drawableA0A.setBounds(0, 0, Math.round(drawableA0A.getIntrinsicWidth() * 0.55f), Math.round(drawableA0A.getIntrinsicHeight() * 0.55f));
        C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
        c178438aBA05.A2P(fbUserSession);
        C178428aA c178428aA = c178438aBA05.A01;
        c178428aA.A0A = true;
        c178438aBA05.A2R(c178458aD);
        c178438aBA05.A2Q(interfaceC187048r6);
        c178428aA.A02 = 3;
        c178428aA.A00 = C01882._name_removed__res_0x7f19009a;
        C24750yX.A0G(str, 0);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(Spannable.Factory.getInstance().newSpannable(str));
        int iA08 = AbstractC18130li.A08(str, "#", 0, false);
        if (iA08 >= 0) {
            spannableStringBuilderA0A.setSpan(new C36587HZx(drawableA0A, 2), iA08, iA08 + 1, 33);
        }
        spannableStringBuilderA0A.setSpan(new StyleSpan(2), 0, str.length(), 33);
        c178438aBA05.A2S(spannableStringBuilderA0A);
        return c178438aBA05.A2N();
    }

    public static void A0B(C2IM c2im, InterfaceC187048r6 interfaceC187048r6, CharSequence charSequence) {
        c2im.A34(charSequence);
        c2im.A2o(interfaceC187048r6.B0P().B7S());
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 630544312) {
            C183728kj c183728kj = (C183728kj) c89744Gn.A00.A01;
            C181488gO c181488gO = c183728kj.A03;
            InterfaceC30123E9j interfaceC30123E9j = c183728kj.A02;
            C24750yX.A0G(c181488gO, 1);
            if (interfaceC30123E9j != null) {
                interfaceC30123E9j.CPM(c181488gO);
                return null;
            }
        } else if (i == 1305730788) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C183728kj c183728kj2 = (C183728kj) c4aq;
            FbUserSession fbUserSession = c183728kj2.A00;
            C181488gO c181488gO2 = c183728kj2.A03;
            C24750yX.A0G(c41681s6, 0);
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(c181488gO2, 2);
            String str = c181488gO2.A03.A1k;
            if (str != null) {
                C272118f.A01(68038);
                C273318u.A05(C41681s6.A00(c41681s6), 82787);
                MontageCard montageCardA00 = C145666r4.A00(fbUserSession, str);
                if (montageCardA00 != null) {
                    MontageBucketPreview montageBucketPreviewA01 = MontageBucketPreview.A0H.A01(montageCardA00, null, 1, true, false);
                    ((C81053pb) AbstractC272018e.A05(65657)).A01(fbUserSession, EnumC476227t.A04, montageBucketPreviewA01.A03.A00);
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0319  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C178458aD c178458aDA09;
        C178478aF c178478aFA05;
        String strA0t;
        C1GB c1gbA0A;
        String str;
        String str2;
        List listA0t;
        int length;
        String str3;
        MessageRepliedTo messageRepliedTo;
        ParticipantInfo participantInfo;
        Uri uriA04;
        C1GB c1gbA07;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A03;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c181488gO, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C273418w c273418wA01 = C273318u.A01(context, 67071);
        C273418w c273418wA00 = C273318u.A00(67372);
        C273418w c273418wA002 = C273518x.A00(16710);
        C273418w c273418wA003 = C273318u.A00(67388);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 115408);
        C8Z1 c8z1 = (C8Z1) C1C7.A02(null, fbUserSession, 68163);
        Message message = c181488gO.A03;
        Integer numA01 = c8z1.A01(message, c181488gO.A04, c181488gO.A0G);
        if (numA01 == C0RG.A15) {
            C18960nH.A0G("M4MessageReplyComponent", "Unexpected type for reply content");
            return null;
        }
        C183868ky c183868ky = (C183868ky) c273418wA02.A00.get();
        C8W9 c8w9 = (C8W9) c273418wA01.A00.get();
        c273418wA00.A00.get();
        C45761zk c45761zk = (C45761zk) c273418wA002.A00.get();
        c273418wA003.A00.get();
        C169397vs c169397vsA01 = C84583wT.A01(interfaceC187048r6.BIk());
        switch (numA01.intValue()) {
            case 0:
                messageRepliedTo = message.A0G;
                if (messageRepliedTo != null || (strA0t = messageRepliedTo.A0E) == null || strA0t.length() == 0) {
                    return null;
                }
                c178458aDA09 = A09(c181488gO, false);
                c178478aFA05 = C178468aE.A05(c41681s6);
                c178478aFA05.A2P(fbUserSession);
                C178438aB c178438aBA05 = C178428aA.A05(c41681s6);
                c178438aBA05.A2P(fbUserSession);
                C178428aA c178428aA = c178438aBA05.A01;
                c178428aA.A0A = true;
                c178438aBA05.A2R(c178458aDA09);
                c178438aBA05.A2Q(interfaceC187048r6);
                c178428aA.A02 = 3;
                c178428aA.A00 = C01882._name_removed__res_0x7f19009a;
                c178438aBA05.A2S(c183868ky.A05(strA0t, C183868ky.A00(c183868ky)));
                c1gbA0A = c178438aBA05.A2N();
                c178478aFA05.A2Q(c1gbA0A);
                c178478aFA05.A2S(c178458aDA09);
                c178478aFA05.A2R(interfaceC187048r6);
                C178468aE c178468aE = c178478aFA05.A01;
                c178468aE.A08 = true;
                c178478aFA05.A1a(A05(c41681s6));
                c178468aE.A06 = c169397vsA01;
                return c178478aFA05.A2N();
            case 1:
                C184618mH c184618mH = new C184618mH(c41681s6, new C184598mF());
                C184598mF c184598mF = c184618mH.A01;
                c184598mF.A01 = fbUserSession;
                BitSet bitSet = c184618mH.A02;
                bitSet.set(0);
                c184598mF.A06 = c181488gO;
                bitSet.set(1);
                c184598mF.A00 = 153;
                c184618mH.A0c(64.0f);
                c184618mH.A0e(64.0f);
                c184598mF.A02 = interfaceC187048r6;
                bitSet.set(2);
                c184598mF.A03 = A04;
                c184598mF.A05 = null;
                c184618mH.A1a(A05(c41681s6));
                return c184618mH.A2N();
            case 2:
                MessageRepliedTo messageRepliedTo2 = message.A0G;
                if (messageRepliedTo2 == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableListA00 = c8z1.A00(messageRepliedTo2);
                if (!immutableListA00.isEmpty()) {
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) immutableListA00.get(0);
                    if (c181488gO.A0m) {
                        c1gbA07 = C186908qo.A06(fbUserSession, c41681s6, new AE2(fbUserSession, c41681s6, imageAttachmentData, interfaceC187048r6, null, c8z1, c8w9, c181488gO), c181488gO);
                    } else {
                        if (imageAttachmentData == null) {
                            C24750yX.A0F(imageAttachmentData);
                        }
                        c1gbA07 = A07(fbUserSession, c41681s6, imageAttachmentData, interfaceC187048r6, null, c8w9, c181488gO);
                    }
                    return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312513969722628L) ? c1gbA07 : A06(c1gbA07, interfaceC187048r6, c181488gO.A0a);
                }
                return null;
            case 3:
                return AbstractC183828ku.A01(fbUserSession, c41681s6, interfaceC187048r6, c8z1, c181488gO);
            case 4:
                return AbstractC183828ku.A02(fbUserSession, c45761zk, c41681s6, interfaceC187048r6, c181488gO, c169397vsA01);
            case 5:
                return AbstractC183828ku.A00(fbUserSession, c45761zk, c41681s6, interfaceC187048r6, c181488gO, c169397vsA01);
            case 6:
                return new C96R(fbUserSession, interfaceC187048r6, c181488gO, true, true);
            case 7:
            case 8:
            default:
                return null;
            case 9:
                C273418w c273418wA004 = C273518x.A00(32874);
                MessageRepliedTo messageRepliedTo3 = message.A0G;
                if (messageRepliedTo3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC22304AjR interfaceC22304AjR = messageRepliedTo3.A02;
                if (interfaceC22304AjR == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
                ThreadViewColorScheme threadViewColorSchemeAf5 = interfaceC187048r6.Af5();
                Message messageA00 = C4IA.A00(message);
                if (c118265hNBG0 == null) {
                    return null;
                }
                C195219Iu c195219IuA05 = C9QA.A05(c41681s6);
                c195219IuA05.A01.A00 = fbUserSession;
                c195219IuA05.A02.set(2);
                boolean zA04 = ((C82893st) C273418w.A0D(c273418wA004)).A04(messageA00);
                C9QA c9qa = c195219IuA05.A01;
                c9qa.A05 = zA04;
                BitSet bitSet2 = c195219IuA05.A02;
                bitSet2.set(4);
                c9qa.A01 = c118265hNBG0;
                bitSet2.set(5);
                c9qa.A04 = threadViewColorSchemeAf5;
                bitSet2.set(1);
                c9qa.A02 = messageA00;
                bitSet2.set(3);
                c9qa.A03 = C21235ADq.A00;
                bitSet2.set(0);
                c195219IuA05.A1a(A05(c41681s6));
                c195219IuA05.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19009a);
                AbstractC165617oR.A1K(c195219IuA05, c195219IuA05.A02, c195219IuA05.A03);
                C9QA c9qa2 = c195219IuA05.A01;
                C24750yX.A0C(c9qa2);
                C65w c65wA05 = C1289865v.A05(c41681s6);
                c65wA05.A2Q(fbUserSession);
                c65wA05.A2R(c9qa2);
                c65wA05.A0U(0.6f);
                c65wA05.A2P(interfaceC187048r6.BJE());
                C1289965x c1289965x = new C1289965x();
                c1289965x.A00(context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000a));
                c65wA05.A01.A05 = new C1290065y(c1289965x);
                return c65wA05.A2N();
            case 10:
                MessageRepliedTo messageRepliedTo4 = message.A0G;
                if (messageRepliedTo4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str4 = messageRepliedTo4.A0E;
                if (str4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0Z = AbstractC10760Rg.A0Z(str4, " #");
                c178458aDA09 = A09(c181488gO, false);
                c178478aFA05 = C178468aE.A05(c41681s6);
                c178478aFA05.A2P(fbUserSession);
                c1gbA0A = A0A(fbUserSession, EnumC34131dQ.A5p, c45761zk, c41681s6, interfaceC187048r6, c178458aDA09, strA0Z);
                c178478aFA05.A2Q(c1gbA0A);
                c178478aFA05.A2S(c178458aDA09);
                c178478aFA05.A2R(interfaceC187048r6);
                C178468aE c178468aE2 = c178478aFA05.A01;
                c178468aE2.A08 = true;
                c178478aFA05.A1a(A05(c41681s6));
                c178468aE2.A06 = c169397vsA01;
                return c178478aFA05.A2N();
            case 11:
                if (message.A0G == null) {
                    throw AnonymousClass001.A0O();
                }
                c178458aDA09 = A09(c181488gO, true);
                c178478aFA05 = C178468aE.A05(c41681s6);
                c178478aFA05.A2P(fbUserSession);
                strA0t = C18N.A0t(context, 2132019296);
                C178438aB c178438aBA052 = C178428aA.A05(c41681s6);
                c178438aBA052.A2P(fbUserSession);
                C178428aA c178428aA2 = c178438aBA052.A01;
                c178428aA2.A0A = true;
                c178438aBA052.A2R(c178458aDA09);
                c178438aBA052.A2Q(interfaceC187048r6);
                c178428aA2.A02 = 3;
                c178428aA2.A00 = C01882._name_removed__res_0x7f19009a;
                c178438aBA052.A2S(c183868ky.A05(strA0t, C183868ky.A00(c183868ky)));
                c1gbA0A = c178438aBA052.A2N();
                c178478aFA05.A2Q(c1gbA0A);
                c178478aFA05.A2S(c178458aDA09);
                c178478aFA05.A2R(interfaceC187048r6);
                C178468aE c178468aE22 = c178478aFA05.A01;
                c178468aE22.A08 = true;
                c178478aFA05.A1a(A05(c41681s6));
                c178468aE22.A06 = c169397vsA01;
                return c178478aFA05.A2N();
            case 12:
                MessageRepliedTo messageRepliedTo5 = message.A0G;
                C2IM c2imA05 = null;
                String str5 = messageRepliedTo5 != null ? messageRepliedTo5.A0E : null;
                str = "M4MessageReplyComponent";
                if (messageRepliedTo5 != null && str5 != null && str5.length() != 0) {
                    List listA0x = AbstractC93744aC.A0x(str5, "\\n", 0);
                    if (listA0x.isEmpty()) {
                        listA0t = C17700kr.A00;
                        String[] strArrA1b = C18N.A1b(listA0t, 0);
                        length = strArrA1b.length;
                        if (length < 2) {
                        }
                    } else {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                                length = strArrA1b2.length;
                                if (length < 2) {
                                    str2 = "Music note format invalid";
                                } else {
                                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                                    C2IM c2imA052 = C2IK.A05(c41681s6, 0);
                                    A0B(c2imA052, interfaceC187048r6, strArrA1b2[0]);
                                    c2imA052.A2t(C01882._name_removed__res_0x7f190117);
                                    c26uA01.A2O(c2imA052);
                                    C2IM c2imA053 = C2IK.A05(c41681s6, 0);
                                    c2imA053.A34(strArrA1b2[1]);
                                    c2imA053.A2o(interfaceC187048r6.B0P().BCT());
                                    c2imA053.A2t(C01882._name_removed__res_0x7f190117);
                                    c26uA01.A2O(c2imA053);
                                    if (length >= 3) {
                                        c2imA05 = C2IK.A05(c41681s6, 0);
                                        A0B(c2imA05, interfaceC187048r6, strArrA1b2[2]);
                                        c2imA05.A2t(C01882._name_removed__res_0x7f190117);
                                    }
                                    c26uA01.A2O(c2imA05);
                                    c26uA01.A1r(AnonymousClass277.HORIZONTAL);
                                    c26uA01.A1N(C01882._name_removed__res_0x7f190058);
                                    c26uA01.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19009a);
                                    c1gbA0A = c26uA01.A00;
                                    if (c1gbA0A == null) {
                                        return null;
                                    }
                                    c178458aDA09 = A09(c181488gO, false);
                                    c178478aFA05 = C178468aE.A05(c41681s6);
                                    c178478aFA05.A2P(fbUserSession);
                                }
                            }
                        }
                        listA0t = C17700kr.A00;
                        String[] strArrA1b22 = C18N.A1b(listA0t, 0);
                        length = strArrA1b22.length;
                        if (length < 2) {
                        }
                    }
                    c178478aFA05.A2Q(c1gbA0A);
                    c178478aFA05.A2S(c178458aDA09);
                    c178478aFA05.A2R(interfaceC187048r6);
                    C178468aE c178468aE222 = c178478aFA05.A01;
                    c178468aE222.A08 = true;
                    c178478aFA05.A1a(A05(c41681s6));
                    c178468aE222.A06 = c169397vsA01;
                    return c178478aFA05.A2N();
                }
                str2 = "Music note text is null or empty";
                C18960nH.A0E(str, str2);
                return null;
            case 13:
                c178458aDA09 = A09(c181488gO, false);
                MessageRepliedTo messageRepliedTo6 = message.A0G;
                if (messageRepliedTo6 != null && (participantInfo = messageRepliedTo6.A04) != null) {
                    String str6 = participantInfo.A0A.A00;
                    SecretString secretString = participantInfo.A0C;
                    String str7 = secretString != null ? secretString.A00 : null;
                    String str8 = messageRepliedTo6.A0E;
                    if (str6 != null && str6.length() != 0 && str8 != null && str8.length() != 0) {
                        c178478aFA05 = C178468aE.A05(c41681s6);
                        c178478aFA05.A2P(fbUserSession);
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                        AbstractC93744aC.A1D(c26uA012, enumC45451zD);
                        AbstractC165617oR.A1B(c26uA012, EnumC45451zD.A08);
                        AbstractC165617oR.A1D(c26uA012, enumC45451zD);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        AbstractC165617oR.A1B(anonymousClass273A01, EnumC45451zD.A07);
                        anonymousClass273A01.A2U();
                        C53E c53eA06 = C53C.A06(c41681s6);
                        if (str7 == null) {
                            uriA04 = null;
                        } else {
                            try {
                                uriA04 = C0C4.A04(str7);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA04 = null;
                            }
                        }
                        c53eA06.A2P(uriA04);
                        c53eA06.A0a(24.0f);
                        c53eA06.A0p(24.0f);
                        c53eA06.A2T(CallerContext.A0B("M4MessageReplyComponentSpec"));
                        C53G c53gA0Q = AbstractC165627oS.A0Q();
                        ((HTF) c53gA0Q).A05 = C53V.A05;
                        AbstractC165617oR.A18(c53eA06, c53gA0Q);
                        C18O.A13(c53eA06, enumC45451zD, AnonymousClass277.END);
                        c53eA06.A0D();
                        anonymousClass273A01.A2P(c53eA06.A00);
                        C29T c29t = C29T.A04;
                        C29V c29v = C29V.A0B;
                        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                        C29W c29w = C29W.A08;
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                        anonymousClass273A01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t, migColorSchemeA0m, null, str6, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                        c26uA012.A2O(anonymousClass273A01);
                        c1gbA0A = AbstractC165607oQ.A0X(c26uA012, new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, C29T.A03, AbstractC93734aB.A0m(interfaceC187048r6), null, str8, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                        c178478aFA05.A2Q(c1gbA0A);
                        c178478aFA05.A2S(c178458aDA09);
                        c178478aFA05.A2R(interfaceC187048r6);
                        C178468aE c178468aE2222 = c178478aFA05.A01;
                        c178468aE2222.A08 = true;
                        c178478aFA05.A1a(A05(c41681s6));
                        c178468aE2222.A06 = c169397vsA01;
                        return c178478aFA05.A2N();
                    }
                }
                messageRepliedTo = message.A0G;
                return messageRepliedTo != null ? null : null;
            case 14:
                MessageRepliedTo messageRepliedTo7 = message.A0G;
                str = "M4MessageReplyComponent";
                if (messageRepliedTo7 == null || (str3 = messageRepliedTo7.A0E) == null || str3.length() == 0) {
                    str2 = "Note prompt response reply attribution text is null or empty";
                } else {
                    NoteMetadata noteMetadata = message.A0v;
                    if (noteMetadata == null) {
                        str2 = "NoteMetadata is null";
                    } else {
                        C9DK c9dkA0E = noteMetadata.A00.A0E();
                        if (c9dkA0E == null) {
                            str2 = "PromptInfo is null";
                        } else {
                            AbstractC187648sH abstractC187648sHA02 = c9dkA0E.A02(C9DJ.class, AbstractC93724aA.A00(448));
                            C9DL c9dl = abstractC187648sHA02 != null ? new C9DL(abstractC187648sHA02.A00) : null;
                            AbstractC187648sH abstractC187648sHA022 = c9dkA0E.A02(C9DH.class, AbstractC93724aA.A00(446));
                            C9DL c9dl2 = abstractC187648sHA022 != null ? new C9DL(abstractC187648sHA022.A00) : null;
                            AbstractC187648sH abstractC187648sHA023 = c9dkA0E.A02(C9DI.class, AbstractC93724aA.A00(447));
                            C9DL c9dl3 = abstractC187648sHA023 != null ? new C9DL(abstractC187648sHA023.A00) : null;
                            if (c9dl != null && c9dl2 != null && c9dl3 != null) {
                                JSONObject jSONObject = c9dl.A00;
                                String strA0r = AbstractC93744aC.A0r(C24750yX.A05(str3, jSONObject.optInt("offset"), jSONObject.optInt("offset") + jSONObject.optInt("length")));
                                JSONObject jSONObject2 = c9dl2.A00;
                                String strA0r2 = AbstractC93744aC.A0r(C24750yX.A05(str3, jSONObject2.optInt("offset"), jSONObject2.optInt("offset") + jSONObject2.optInt("length")));
                                String strA0r3 = AbstractC93744aC.A0r(AbstractC93734aB.A18(str3, c9dl3.A00.optInt("offset")));
                                if (strA0r != null && strA0r.length() != 0 && strA0r2 != null && strA0r2.length() != 0 && strA0r3 != null && strA0r3.length() != 0) {
                                    C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                                    C2IM c2imA054 = C2IK.A05(c41681s6, 0);
                                    A0B(c2imA054, interfaceC187048r6, strA0r);
                                    c2imA054.A2t(C01882._name_removed__res_0x7f190117);
                                    c26uA013.A2O(c2imA054);
                                    C2IM c2imA055 = C2IK.A05(c41681s6, 0);
                                    A0B(c2imA055, interfaceC187048r6, strA0r2);
                                    c2imA055.A2t(C01882._name_removed__res_0x7f190117);
                                    c26uA013.A2O(c2imA055);
                                    C2IM c2imA056 = C2IK.A05(c41681s6, 0);
                                    A0B(c2imA056, interfaceC187048r6, strA0r3);
                                    c2imA056.A2t(C01882._name_removed__res_0x7f190117);
                                    c26uA013.A2O(c2imA056);
                                    c26uA013.A1r(AnonymousClass277.HORIZONTAL);
                                    c26uA013.A1N(C01882._name_removed__res_0x7f190058);
                                    c26uA013.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19009a);
                                    c1gbA0A = c26uA013.A00;
                                    if (c1gbA0A == null) {
                                        return null;
                                    }
                                    c178458aDA09 = A09(c181488gO, false);
                                    c178478aFA05 = C178468aE.A05(c41681s6);
                                    c178478aFA05.A2P(fbUserSession);
                                    c178478aFA05.A2Q(c1gbA0A);
                                    c178478aFA05.A2S(c178458aDA09);
                                    c178478aFA05.A2R(interfaceC187048r6);
                                    C178468aE c178468aE22222 = c178478aFA05.A01;
                                    c178468aE22222.A08 = true;
                                    c178478aFA05.A1a(A05(c41681s6));
                                    c178468aE22222.A06 = c169397vsA01;
                                    return c178478aFA05.A2N();
                                }
                                str2 = "Note prompt response reply attribution format is invalid";
                            }
                        }
                    }
                }
                C18960nH.A0E(str, str2);
                return null;
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A02, this.A01};
    }
}
