package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.TypedValue;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.CustomButton;
import com.facebook.messaging.integrity.frx.model.InfoItem;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningAdditionalActionsPageConfig;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ewk */
/* loaded from: classes7.dex */
public final class C31980Ewk extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public C34445GSt A02;
    public AdditionalActionsPage A03;
    public FeedbackReportFragment A04;
    public MigColorScheme A05;

    public static final InterfaceC163557ke A05(Context context, C29T c29t, C29T c29t2, C34233GDv c34233GDv, MigColorScheme migColorScheme, int i, boolean z, boolean z2) {
        int iA00 = EnumC45451zD.A06.A00();
        float fApplyDimension = TypedValue.applyDimension(1, 18.0f, C18O.A08(context));
        ImmutableList.Builder builder = ImmutableList.builder();
        C5CF c5cf = C5CF.A0A;
        LinkedList linkedListA11 = C18N.A11();
        CharSequence charSequenceA01 = c34233GDv.A01();
        CharSequence charSequenceA00 = c34233GDv.A00();
        long jA03 = AbstractC93744aC.A03(charSequenceA01, charSequenceA00);
        C109875De c109875DeA01 = AbstractC22743Aqr.A01(charSequenceA00, 6);
        linkedListA11.add(new C5EA(migColorScheme.Ab7(), z ? fApplyDimension : 0.0f, z2 ? fApplyDimension : 0.0f));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        int iA002 = enumC45451zD.A00();
        int i2 = z ? iA00 : 0;
        int iA003 = enumC45451zD.A00();
        if (!z2) {
            iA00 = 0;
        }
        C5E2 c5e2 = new C5E2();
        c5e2.A01 = iA002;
        c5e2.A03 = i2;
        c5e2.A02 = iA003;
        c5e2.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        linkedListA11.add(c5e2);
        C79793nF c79793nF = C79793nF.A02;
        C5CG c5cg = new C5CG(AbstractC49822Hj.A04(c29t).A00(context), Layout.Alignment.ALIGN_NORMAL, AbstractC49822Hj.A03(c29t).textSizeSp, migColorScheme.B7S(), i, true);
        C5CH c5ch = new C5CH(AbstractC49822Hj.A04(c29t2).A00(context), AbstractC49822Hj.A03(c29t2).textSizeSp, migColorScheme.BCT(), true, true);
        if (!z) {
            enumC45451zD = EnumC45451zD.A04;
        }
        C5CF c5cf2 = new C5CF(c5cg, c5ch, c79793nF, 56, 16, 16, enumC45451zD.A00(), z2 ? enumC45451zD.A00() : 0, 16, 0);
        C5DG c5dgA01 = AbstractC113435Tt.A01(charSequenceA01, i);
        return C5CK.A00(c5dgA01 != null ? c5dgA01 : null, c109875DeA01, null, c5cf2, builder, null, linkedListA11, jA03);
    }

    private final C34233GDv A06(InterfaceC881248q interfaceC881248q, C34445GSt c34445GSt, InfoItem infoItem, C34357GJs c34357GJs, EFW efw, String str, String str2) {
        String str3 = infoItem.A00;
        if (str2 == null) {
            str2 = c34357GJs.A01(c34445GSt.A09);
        }
        Resources resourcesA0E = AbstractC22358AkJ.A0E(interfaceC881248q.AgU());
        MigColorScheme migColorScheme = this.A05;
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(AbstractC480329m.A00(interfaceC881248q), new ViewOnClickListenerC34481GaB(str2, c34445GSt, 1), migColorScheme, efw);
        C24750yX.A0G(migColorScheme, 3);
        CharSequence charSequenceA00 = str3;
        if (str3 != null) {
            int length = str3.length();
            charSequenceA00 = str3;
            charSequenceA00 = str3;
            if (length != 0 && str2 != null) {
                charSequenceA00 = str3;
                if (str2.length() != 0) {
                    charSequenceA00 = str3;
                    if (str.length() != 0) {
                        charSequenceA00 = C34357GJs.A00(resourcesA0E, abstractC30254EFdA0h, str3, str, migColorScheme.AwF());
                    }
                }
            }
        }
        CharSequence charSequence = null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String str4 = infoItem.A01;
        HashSet hashSetA0m = ECJ.A0m(str4, "title", hashSetA0x, hashSetA0x);
        if (charSequenceA00 != null) {
            charSequence = charSequenceA00;
            hashSetA0m = AbstractC22362AkN.A13("subtitle", hashSetA0m);
        }
        return new C34233GDv(charSequence, str4, hashSetA0m);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A07(Resources resources, C34357GJs c34357GJs, FeedbackReportFragment feedbackReportFragment, ThreadSummary threadSummary, ImmutableList.Builder builder, String str, boolean z) throws Resources.NotFoundException {
        AnonymousClass576 anonymousClass576A03;
        String str2;
        String str3;
        boolean z2;
        int i;
        AdditionalActionsPage additionalActionsPage = this.A03;
        ImmutableList immutableList = additionalActionsPage.A01;
        if (immutableList.isEmpty()) {
            return;
        }
        if (z) {
            MigColorScheme migColorScheme = this.A05;
            String str4 = additionalActionsPage.A06;
            if (str4 != null) {
                String str5 = additionalActionsPage.A05;
                C27552CxL c27552CxL = new C27552CxL();
                c27552CxL.A02 = AbstractC93744aC.A03(str4, str5);
                c27552CxL.A07 = str4;
                c27552CxL.A01 = 3;
                c27552CxL.A05 = str5;
                C24750yX.A0G(migColorScheme, 0);
                c27552CxL.A04 = migColorScheme;
                c27552CxL.A00 = 5;
                builder.add((Object) c27552CxL.A00());
            }
        }
        MigColorScheme migColorScheme2 = this.A05;
        C33789Fvk c33789Fvk = new C33789Fvk(this.A02);
        C18O.A1P(migColorScheme2, 3, feedbackReportFragment);
        C24750yX.A0G(c34357GJs, 10);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            AdditionalAction additionalAction = (AdditionalAction) it.next();
            String strA0l = additionalAction.A03;
            if (AbstractC18130li.A0Q(strA0l)) {
                strA0l = additionalAction.A05;
            }
            C24750yX.A0E(strA0l);
            String strA0l2 = additionalAction.A02;
            if (strA0l2 == null || AbstractC18130li.A0Q(strA0l2)) {
                strA0l2 = additionalAction.A04;
            }
            boolean z3 = additionalAction.A09;
            if (z3) {
                strA0l = additionalAction.A05;
            }
            C24750yX.A0F(strA0l);
            if (z3) {
                strA0l2 = additionalAction.A04;
            }
            if (threadSummary != null) {
                ThreadKey threadKey = threadSummary.A0i;
                if (threadKey.A15()) {
                    User user = feedbackReportFragment.A0Q;
                    FLF flfA01 = additionalAction.A01();
                    C24750yX.A0C(flfA01);
                    ImmutableList immutableList2 = threadSummary.A1B;
                    C24750yX.A0C(immutableList2);
                    if (flfA01 != FLF.A05 || user == null) {
                        if (flfA01 == FLF.A0A) {
                            z3 = !A0C(immutableList2, str);
                        }
                    } else if (user.A02() != C2MA.FULLY_BLOCKED) {
                    }
                    boolean zA12 = threadKey.A12();
                    int iOrdinal = flfA01.ordinal();
                    if (iOrdinal != 4) {
                        if (iOrdinal == 8 && A0C(immutableList2, str)) {
                            strA0l = resources.getString(2132022962);
                            C24750yX.A0F(strA0l);
                        }
                        if (iOrdinal == 4) {
                            if (iOrdinal == 8 && A0C(immutableList2, str)) {
                                strA0l2 = resources.getString(2132022961);
                            }
                        } else if (zA12) {
                            C2MA c2maA02 = C2MA.NOT_BLOCKED;
                            if (user != null) {
                                str3 = user.A0a.firstName;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                c2maA02 = user.A02();
                                z2 = user.A05;
                            } else {
                                str3 = "";
                                z2 = false;
                            }
                            if (!AbstractC93754aD.A1Y(c34357GJs.A00)) {
                                boolean z4 = z2;
                                int iOrdinal2 = c2maA02.ordinal();
                                if (iOrdinal2 == 1) {
                                    i = 2132022955;
                                } else if (iOrdinal2 != 2) {
                                    i = 2132022958;
                                    if (z4) {
                                        i = 2132022959;
                                    }
                                } else {
                                    strA0l2 = resources.getString(2132022957);
                                    C24750yX.A0C(strA0l2);
                                }
                                strA0l2 = AbstractC93744aC.A0l(resources, str3, i);
                                C24750yX.A0C(strA0l2);
                            }
                        }
                    } else {
                        if (zA12) {
                            if (user != null) {
                                str2 = user.A0a.firstName;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                C2MA c2maA022 = user.A02();
                                int i2 = (c2maA022 == C2MA.BLOCKED_ON_MESSENGER || c2maA022 == C2MA.FULLY_BLOCKED) ? 2132022956 : 2132022960;
                                strA0l = AbstractC93744aC.A0l(resources, str2, i2);
                                C24750yX.A0F(strA0l);
                            } else {
                                str2 = "";
                            }
                            strA0l = AbstractC93744aC.A0l(resources, str2, i2);
                            C24750yX.A0F(strA0l);
                        }
                        if (iOrdinal == 4) {
                        }
                    }
                }
            }
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = additionalAction.A01().ordinal();
            c1083656wA0c.A05(migColorScheme2);
            c1083656wA0c.A02 = AbstractC22743Aqr.A01(strA0l2, 5);
            c1083656wA0c.A0C = z3;
            Gv2.A00(c1083656wA0c, additionalAction, c33789Fvk, 13);
            C5DG c5dgA01 = AbstractC113435Tt.A01(strA0l, 3);
            if (c5dgA01 != null) {
                c1083656wA0c.A03(c5dgA01);
            }
            c1083656wA0c.A04(additionalAction.A08 ? EnumC1083756x.DESTRUCTIVE : EnumC1083756x.REGULAR);
            if (additionalAction.A09) {
                EnumC34141dR enumC34141dRA00 = additionalAction.A00();
                C24750yX.A0C(enumC34141dRA00);
                anonymousClass576A03 = new AnonymousClass576(enumC34141dRA00, C2JK.SIZE_32, null, new GwI(additionalAction, c33789Fvk, 0), migColorScheme2, C0RG.A0C, additionalAction.A05, 2, true);
            } else {
                EnumC34141dR enumC34141dRA002 = additionalAction.A00();
                C24750yX.A0C(enumC34141dRA002);
                anonymousClass576A03 = DAC.A03(enumC34141dRA002, C2JK.SIZE_32, migColorScheme2);
            }
            AbstractC22355AkG.A1S(c1083656wA0c, anonymousClass576A03);
            AbstractC22354AkF.A1V(c1083656wA0c, builder);
        }
    }

    private final void A08(FbUserSession fbUserSession, C56862gg c56862gg, InterfaceC881248q interfaceC881248q, C32883Fdx c32883Fdx, C36571hz c36571hz, InterfaceC22274Aiu interfaceC22274Aiu, MigColorScheme migColorScheme, User user, ImmutableList.Builder builder, String str) {
        String str2;
        int i;
        Object[] objArr;
        if (user == null || (str2 = user.A0a.displayName) == null || str2.length() == 0) {
            return;
        }
        if (str != null && str.length() != 0) {
            A0B(C29V.A09, C29T.A0D, migColorScheme, builder, str);
        }
        C27650CzL c27650CzL = new C27650CzL();
        c27650CzL.A06(str2);
        int iA1Z = AbstractC22357AkI.A1Z(c56862gg);
        c27650CzL.A05(AbstractC22359AkK.A11(c32883Fdx.A02, AbstractC22357AkI.A12(c56862gg.A06(), user.A0S * 1000), 2132026233));
        int i2 = user.A0H;
        HT1 ht1 = c32883Fdx.A02;
        if (i2 > 0) {
            i = 2132026222;
            objArr = new Object[iA1Z];
        } else {
            i = 2132026232;
            objArr = new Object[iA1Z];
            i2 = user.A0J;
        }
        objArr[0] = Integer.valueOf(i2);
        c27650CzL.A02 = AnonymousClass570.A00(ECF.A1E(ht1, objArr, i));
        c27650CzL.A04(c36571hz.A0Q(user));
        c27650CzL.A03(migColorScheme);
        c27650CzL.A05 = new C35586Gun(0, fbUserSession, interfaceC22274Aiu, user, interfaceC881248q);
        builder.add((Object) c27650CzL.A00());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A09(InterfaceC881248q interfaceC881248q, C34445GSt c34445GSt, C34357GJs c34357GJs, C33790Fvl c33790Fvl, EFW efw, ImmutableList.Builder builder) {
        boolean z;
        boolean z2;
        ImmutableList.Builder builder2;
        boolean z3;
        AdditionalActionsPage additionalActionsPage = this.A03;
        ImmutableList immutableList = additionalActionsPage.A03;
        if (immutableList == null || immutableList.isEmpty()) {
            return;
        }
        ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfigA01 = additionalActionsPage.A01();
        C24750yX.A0C(proactiveWarningAdditionalActionsPageConfigA01);
        boolean z4 = proactiveWarningAdditionalActionsPageConfigA01.A05;
        if (z4 && proactiveWarningAdditionalActionsPageConfigA01.A03) {
            z = true;
            if (!additionalActionsPage.A0D) {
            }
        } else {
            z = false;
        }
        if (z4 && proactiveWarningAdditionalActionsPageConfigA01.A04) {
            z2 = true;
            if (!additionalActionsPage.A0D) {
            }
        } else {
            z2 = false;
        }
        if (z || z2) {
            builder2 = ImmutableList.builder();
            if (!immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        break;
                    }
                    InfoItem infoItem = (InfoItem) next;
                    if (!z2 || i != immutableList.size() - 2) {
                        C24750yX.A0F(infoItem);
                        HashSet hashSetA13 = ECH.A13(infoItem, 0);
                        String str = infoItem.A01;
                        HashSet hashSetA0m = ECJ.A0m(str, "title", hashSetA13, hashSetA13);
                        String str2 = infoItem.A00;
                        C2N6.A07(str2, "subtitle");
                        builder2.add((Object) new C34233GDv(str2, str, AbstractC22362AkN.A13("subtitle", hashSetA0m)));
                    }
                    i = i2;
                }
                C24750yX.A0C(AbstractC165607oQ.A09(interfaceC881248q.AgU()));
                if (z2 && immutableList.size() >= 2) {
                    String strBGV = ((MobileConfigUnsafeContext) ECG.A0d(68360)).BGV(C1DO.A0A, "", 36887206362678997L);
                    C24750yX.A0C(strBGV);
                    InfoItem infoItem2 = (InfoItem) immutableList.get(immutableList.size() - 2);
                    C24750yX.A0F(infoItem2);
                    builder2.add((Object) A06(interfaceC881248q, c34445GSt, infoItem2, c34357GJs, efw, AbstractC480029j.A08(interfaceC881248q, 2132022965), strBGV));
                }
                if (z) {
                    InfoItem infoItem3 = (InfoItem) immutableList.get(ECF.A06(immutableList));
                    C24750yX.A0F(infoItem3);
                    builder2.add((Object) A06(interfaceC881248q, c34445GSt, infoItem3, c34357GJs, efw, AbstractC480029j.A08(interfaceC881248q, 2132022968), null));
                }
            }
            AbstractC16250gj.A1L();
            throw C0RU.createAndThrow();
        }
        builder2 = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            InfoItem infoItem4 = (InfoItem) c4ggA0e.next();
            C24750yX.A0F(infoItem4);
            HashSet hashSetA132 = ECH.A13(infoItem4, 0);
            String str3 = infoItem4.A01;
            HashSet hashSetA0m2 = ECJ.A0m(str3, "title", hashSetA132, hashSetA132);
            String str4 = infoItem4.A00;
            C2N6.A07(str4, "subtitle");
            builder2.add((Object) new C34233GDv(str4, str3, AbstractC22362AkN.A13("subtitle", hashSetA0m2)));
        }
        ImmutableList immutableListA01 = C1C4.A01(builder2);
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        MigColorScheme migColorScheme = this.A05;
        C24750yX.A0G(migColorScheme, 3);
        int size = immutableListA01.size();
        C34233GDv c34233GDv = c33790Fvl.A00;
        if (c34233GDv != null) {
            builder.add((Object) A05(contextA00, C29T.A0D, C29T.A09, c34233GDv, migColorScheme, 4, true, false));
        }
        Iterator<E> it2 = immutableListA01.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C34233GDv c34233GDv2 = (C34233GDv) next2;
            C24750yX.A0F(c34233GDv2);
            if (i3 == 0) {
                z3 = true;
                if (c33790Fvl.A00 != null) {
                    z3 = false;
                }
            }
            builder.add((Object) A05(contextA00, C29T.A0C, C29T.A09, c34233GDv2, migColorScheme, 2, z3, AnonymousClass001.A1P(i3, size - 1)));
            i3 = i4;
        }
    }

    private final void A0A(InterfaceC881248q interfaceC881248q, C34445GSt c34445GSt, C34357GJs c34357GJs, EFW efw, ImmutableList.Builder builder) {
        AdditionalActionsPage additionalActionsPage = this.A03;
        boolean z = additionalActionsPage.A0D;
        String str = additionalActionsPage.A08;
        CharSequence charSequenceA00 = str;
        if (z) {
            String strA01 = c34357GJs.A01(c34445GSt.A09);
            Resources resourcesA0E = AbstractC22358AkJ.A0E(interfaceC881248q.AgU());
            MigColorScheme migColorScheme = this.A05;
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(AbstractC480329m.A00(interfaceC881248q), new ViewOnClickListenerC34481GaB(strA01, c34445GSt, 1), migColorScheme, efw);
            C24750yX.A0G(migColorScheme, 2);
            charSequenceA00 = str;
            if (str != null) {
                int length = str.length();
                charSequenceA00 = str;
                if (length != 0) {
                    charSequenceA00 = str;
                    if (strA01.length() != 0) {
                        charSequenceA00 = C34357GJs.A00(resourcesA0E, abstractC30254EFdA0h, str, AbstractC93744aC.A0k(resourcesA0E, 2132022967), migColorScheme.B7S());
                    }
                }
            }
        }
        String str2 = additionalActionsPage.A09;
        if (str2 != null) {
            MigColorScheme migColorScheme2 = this.A05;
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            ECG.A1N(c1083656wA0c, str2);
            c1083656wA0c.A02 = AbstractC22743Aqr.A00(charSequenceA00);
            C5DG c5dgA01 = AbstractC113435Tt.A01(str2, 3);
            if (c5dgA01 != null) {
                c1083656wA0c.A03(c5dgA01);
            } else {
                c1083656wA0c.A08(str2);
            }
            c1083656wA0c.A01();
            c1083656wA0c.A05(migColorScheme2);
            int iA00 = AbstractC22353AkE.A00();
            C5E2 c5e2 = new C5E2();
            c5e2.A01 = 0;
            c5e2.A03 = 0;
            c5e2.A02 = 0;
            c5e2.A00 = iA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1083656wA0c.A02(c5e2);
            AbstractC22354AkF.A1V(c1083656wA0c, builder);
        }
    }

    public static final void A0B(C29V c29v, C29T c29t, MigColorScheme migColorScheme, ImmutableList.Builder builder, String str) {
        if (str != null) {
            int i = D9Y.A01;
            LightColorScheme.A00();
            C24750yX.A0G(migColorScheme, 0);
            builder.add((Object) D9Y.A00(c29v, c29t, migColorScheme, str, AbstractC22353AkE.A00(), AbstractC22353AkE.A01(), AbstractC22353AkE.A02(), -1L, false));
        }
    }

    public static final boolean A0C(ImmutableList immutableList, String str) {
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            if (str.equals(ECI.A11(it))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C34445GSt c34445GSt;
        C41681s6 c41681s6;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(100055);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(AbstractC480329m.A00(c479229a), 100132);
        C271918d c271918dA0J2 = AbstractC22352AkD.A0J(AbstractC480329m.A00(c479229a), 69585);
        C34357GJs c34357GJs = (C34357GJs) AbstractC272018e.A05(100058);
        C271818c c271818cA00 = C271818c.A00(65554);
        FbUserSession fbUserSession = this.A00;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C271918d c271918dA002 = C271918d.A00(101105);
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67147);
        ImmutableList.Builder builder = ImmutableList.builder();
        AdditionalActionsPage additionalActionsPage = this.A03;
        ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfigA01 = additionalActionsPage.A01();
        C24750yX.A0C(proactiveWarningAdditionalActionsPageConfigA01);
        if (proactiveWarningAdditionalActionsPageConfigA01.A05 && proactiveWarningAdditionalActionsPageConfigA01.A02) {
            C24750yX.A0F(builder);
            String str2 = additionalActionsPage.A0A;
            MigColorScheme migColorScheme = this.A05;
            A0B(C29V.A09, C29T.A0D, migColorScheme, builder, str2);
            A08(fbUserSession, (C56862gg) c271818cA00.get(), c479229a, (C32883Fdx) c271918dA0J.get(), (C36571hz) c29931LmA0L.get(), (InterfaceC22274Aiu) c271918dA0J2.get(), migColorScheme, proactiveWarningAdditionalActionsPageConfigA01.A00, builder, null);
            FeedbackReportFragment feedbackReportFragment = this.A04;
            c34445GSt = this.A02;
            ThreadSummary threadSummary = c34445GSt.A0H;
            c41681s6 = c479229a.A06;
            A07(AbstractC22358AkJ.A0E(c41681s6), c34357GJs, feedbackReportFragment, threadSummary, builder, str, false);
            A08(fbUserSession, (C56862gg) c271818cA00.get(), c479229a, (C32883Fdx) c271918dA0J.get(), (C36571hz) c29931LmA0L.get(), (InterfaceC22274Aiu) c271918dA0J2.get(), migColorScheme, proactiveWarningAdditionalActionsPageConfigA01.A01, builder, additionalActionsPage.A06);
        } else if (additionalActionsPage.A0C) {
            c34445GSt = this.A02;
            C24750yX.A0F(builder);
            A0A(c479229a, c34445GSt, c34357GJs, (EFW) c271918dA002.get(), builder);
            FeedbackReportFragment feedbackReportFragment2 = this.A04;
            ThreadSummary threadSummary2 = c34445GSt.A0H;
            c41681s6 = c479229a.A06;
            A07(AbstractC22358AkJ.A0E(c41681s6), c34357GJs, feedbackReportFragment2, threadSummary2, builder, str, true);
            ImmutableList immutableList = additionalActionsPage.A03;
            String str3 = additionalActionsPage.A0A;
            if (immutableList != null && !immutableList.isEmpty() && str3 != null && str3.length() != 0) {
                C33790Fvl c33790Fvl = (C33790Fvl) c271918dA00.get();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                c33790Fvl.A00 = new C34233GDv(null, str3, AbstractC93764aE.A0e("title", hashSetA0x, hashSetA0x));
            }
            A09(c479229a, c34445GSt, c34357GJs, (C33790Fvl) c271918dA00.get(), (EFW) c271918dA002.get(), builder);
        } else {
            C24750yX.A0F(builder);
            String str4 = additionalActionsPage.A0A;
            A0B(C29V.A09, C29T.A07, this.A05, builder, str4);
            c34445GSt = this.A02;
            A0A(c479229a, c34445GSt, c34357GJs, (EFW) c271918dA002.get(), builder);
            A09(c479229a, c34445GSt, c34357GJs, (C33790Fvl) c271918dA00.get(), (EFW) c271918dA002.get(), builder);
            FeedbackReportFragment feedbackReportFragment3 = this.A04;
            ThreadSummary threadSummary3 = c34445GSt.A0H;
            c41681s6 = c479229a.A06;
            A07(AbstractC22358AkJ.A0E(c41681s6), c34357GJs, feedbackReportFragment3, threadSummary3, builder, str, true);
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme2 = this.A05;
        int iBHB = migColorScheme2.BHB();
        Integer num = C0RG.A00;
        C26T c26tA0Y = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(num, new C480229l(iBHB), 2));
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(this.A01);
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C31881Euy c31881EuyA05 = C32014Exa.A05(c2h4A002.A00);
        c31881EuyA05.A2R(fbUserSession);
        c31881EuyA05.A0Y(1.0f);
        c31881EuyA05.A2S(builder.build());
        c31881EuyA05.A2P(AbstractC22353AkE.A01());
        AbstractC165627oS.A1I(c31881EuyA05.A2N(), c41681s62, c2h4A002, c2h4A00, c29xA00);
        ImmutableList immutableList2 = additionalActionsPage.A02;
        C24750yX.A0C(immutableList2);
        if (!immutableList2.isEmpty()) {
            CustomButton customButton = (CustomButton) immutableList2.get(0);
            C29X c29xA0Q = AbstractC165637oT.A0Q(C61692qy.A01(C80U.A00(null, C0RG.A1O, C18O.A05(EnumC45451zD.A04)), C0RG.A05, ViewOutlineProvider.BOUNDS, 2), num, migColorScheme2.BHB(), 2);
            C2H4 c2h4A003 = C1GB.A00(c41681s62);
            String str5 = customButton.A00;
            C24750yX.A0C(str5);
            c26tA0Y = AbstractC165607oQ.A0Y(new C25098BqR(null, C29V.A0B, new GwI(customButton, c34445GSt, 1), EnumC94054aj.A02, migColorScheme2, str5, null, null, null, true), c41681s62, c2h4A003, c29xA0Q);
        }
        return AbstractC165607oQ.A0Y(c26tA0Y, c41681s6, c2h4A00, c29xA0d);
    }
}
