package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.MentorshipProgramLeavePromptProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.ELs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30408ELs extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G1C A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A04;

    public C30408ELs() {
        super("AdminMessageItemComponent");
    }

    public static final C24430Bff A05(FbUserSession fbUserSession, ImmutableList immutableList, boolean z) {
        if (immutableList == null) {
            return null;
        }
        C24430Bff c24430Bff = new C24430Bff();
        c24430Bff.A00 = fbUserSession;
        c24430Bff.A01 = immutableList;
        c24430Bff.A02 = !z;
        c24430Bff.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24430Bff;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C30408ELs c30408ELs = (C30408ELs) c89744Gn.A00.A01;
            C181488gO c181488gO = c30408ELs.A03;
            G1C g1c = c30408ELs.A02;
            C18P.A1I(c181488gO, g1c);
            g1c.A00.Buu(null, null, c181488gO);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1416678012) {
            G1C g1c2 = ((C30408ELs) c89744Gn.A00.A01).A02;
            C24750yX.A0G(g1c2, 1);
            C6ZV c6zv = g1c2.A01;
            if (c6zv != null) {
                c6zv.A00();
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0553 A[PHI: r19
      0x0553: PHI (r19v2 boolean) = (r19v1 boolean), (r19v0 boolean), (r19v0 boolean) binds: [B:149:0x0510, B:145:0x04fb, B:147:0x0505] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0366  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        ImmutableList immutableListM412of;
        GenericAdminMessageInfo genericAdminMessageInfo;
        int i;
        CharSequence charSequence;
        int length;
        Drawable drawableA01;
        String strA03;
        C2HE c2heA05;
        C2HE c2heA052;
        String strA032;
        C195059Ic c195059IcA05;
        String strA13;
        String strA132;
        String str;
        SpannableString spannableString;
        String strA133;
        C1931799k c1931799k;
        Pair pair;
        Object notificationMessageManageParam;
        int i2;
        Object[] objArr;
        SpannableString spannableStringA00;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A03;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        Capabilities capabilities = this.A04;
        G1C g1c = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC187048r6, capabilities);
        C24750yX.A0G(g1c, 5);
        C30410ELx c30410ELx = (C30410ELx) AbstractC272018e.A05(114983);
        Object objA05 = AbstractC272018e.A05(114984);
        Context context = c41681s6.A0C;
        Resources resourcesA0F = C18N.A0F(context);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        boolean z = false;
        if (C2A7.A0q(message)) {
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo == null) {
                throw AnonymousClass001.A0O();
            }
            immutableListM412of = ImmutableList.m411of((Object) participantInfo);
        } else if (C2A7.A0k(message) || ((genericAdminMessageInfo = message.A0D) != null && "PAGES_CALL_DEFLECTION_UPSELL".equals(genericAdminMessageInfo.A09))) {
            z = true;
            if (AbstractC272018e.A05(66265) != null) {
                C79113lz c79113lzA0l = ECF.A0l();
                c79113lzA0l.A0A = ((User) AbstractC272018e.A05(66265)).A0n;
                c79113lzA0l.A0E = AbstractC22353AkE.A0z((User) AbstractC272018e.A05(66265));
                ParticipantInfo participantInfoA00 = c79113lzA0l.A00();
                EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                ThreadKey threadKey = message.A0V;
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                UserKey userKey = new UserKey(enumC27841Bf, AbstractC93734aB.A15(threadKey));
                C79113lz c79113lzA0l2 = ECF.A0l();
                c79113lzA0l2.A0A = userKey;
                c79113lzA0l2.A0E = "";
                immutableListM412of = ImmutableList.m412of((Object) participantInfoA00, (Object) c79113lzA0l2.A00());
            } else {
                immutableListM412of = null;
            }
        }
        int color = context.getColor(C01872._name_removed__res_0x7f180038);
        int dimensionPixelSize = resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f190030);
        C24750yX.A0G(objA05, 5);
        Resources resources = context.getResources();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        C24750yX.A0F(resources);
        C0DK c0dk = new C0DK(resources, spannableStringBuilder);
        C2A9 c2a9A04 = message.A04();
        C24750yX.A0C(c2a9A04);
        EM4 em4 = EM4.$redex_init_class;
        int iOrdinal = c2a9A04.ordinal();
        if (iOrdinal != 12) {
            if (iOrdinal == 13) {
                i = R.attr._name_removed__res_0x7f040051;
            }
            if (c2a9A04 != C2A9.A08 || c2a9A04 == C2A9.A09) {
                C33948Fyh c33948Fyh = new C33948Fyh(g1c);
                SpannableString spannableString2 = new SpannableString(AbstractC10760Rg.A0M(AbstractC93734aB.A13(message), ' '));
                SpannableString spannableString3 = new SpannableString(context.getResources().getString(2132020269));
                spannableString3.setSpan(new EOF(c33948Fyh, 3), 0, spannableString3.length(), 33);
                spannableString3.setSpan(new ForegroundColorSpan(color), 0, spannableString3.length(), 18);
                CharSequence charSequenceConcat = TextUtils.concat(spannableString2, spannableString3);
                C24750yX.A0C(charSequenceConcat);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                charSequence = charSequenceConcat;
            } else {
                Integer num = c181488gO.A0E;
                C24750yX.A0B(num);
                if (c30410ELx.A01(message, capabilities, num) && C2A7.A0O(message)) {
                    C30410ELx.A00(resources, c0dk, interfaceC187048r6, message, c30410ELx, AbstractC93734aB.A13(message));
                    AbstractC165627oS.A0y(c30410ELx.A01).A7c(spannableStringBuilder, dimensionPixelSize);
                    charSequence = spannableStringBuilder;
                } else {
                    if (c2a9A04 == C2A9.A0K) {
                        String strA134 = AbstractC93734aB.A13(message);
                        c0dk.A05(new ForegroundColorSpan(-65536), 18);
                        c0dk.A03(strA134);
                        c0dk.A03("\u00a0");
                        c0dk.A01();
                    } else if (C2A7.A0q(message)) {
                        c30410ELx.A03.get();
                        boolean zA0B = C2A7.A0B(fbUserSession, message);
                        String strA0k = AbstractC93744aC.A0k(resources, 2132018603);
                        if (zA0B) {
                            i2 = 2132035635;
                            objArr = new Object[]{strA0k};
                        } else {
                            ParticipantInfo participantInfo2 = message.A0L;
                            if (participantInfo2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            String string = participantInfo2.A0A.A00;
                            if (TextUtils.isEmpty(string)) {
                                string = resources.getString(2132021504);
                            }
                            i2 = 2132022877;
                            objArr = new Object[]{string, strA0k};
                        }
                        c0dk.A03(resources.getString(i2, objArr));
                    } else {
                        GenericAdminMessageInfo genericAdminMessageInfo2 = message.A0D;
                        if (genericAdminMessageInfo2 != null) {
                            String str2 = genericAdminMessageInfo2.A09;
                            if ("AD_MANAGE_MESSAGE".equals(str2)) {
                                pair = GG9.A01(resources, c0dk, message, g1c, color);
                                charSequence = (CharSequence) pair.first;
                            } else if ("NOTIFICATION_MESSAGES".equals(str2)) {
                                int iB7S = interfaceC187048r6.B0P().B7S();
                                c0dk.A03(AbstractC93734aB.A13(message));
                                c0dk.A03(" ");
                                Integer num2 = genericAdminMessageInfo2.A08;
                                if (num2 == null || num2 == C0RG.A0j) {
                                    notificationMessageManageParam = ManageBlockingParam.A00;
                                } else {
                                    HVy hVy = NotificationMessageManageParam.CREATOR;
                                    notificationMessageManageParam = new NotificationMessageManageParam(genericAdminMessageInfo2.A0J, FiL.A00(num2));
                                }
                                spannableString = GG9.A00(resources, new EOH(g1c, notificationMessageManageParam, 4), iB7S);
                                c0dk.A03(spannableString);
                                pair = new Pair(c0dk.A00(), true);
                                charSequence = (CharSequence) pair.first;
                            } else {
                                if ("INSTANT_GAME_BOT_INTRO".equals(str2)) {
                                    strA133 = AbstractC93734aB.A13(message);
                                    if (strA133 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    spannableStringBuilder.append((CharSequence) strA133);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) resources.getString(2132023014));
                                    c1931799k = new C1931799k(1, resources, interfaceC187048r6, g1c);
                                } else {
                                    c30410ELx.A03.get();
                                    if (C2A7.A0J(message) || C2A7.A0e(message) || C2A7.A0f(message) || C2A7.A0g(message) || C2A7.A0h(message)) {
                                        strA13 = AbstractC93734aB.A13(message);
                                    } else if (C2A7.A0Z(message)) {
                                        if (genericAdminMessageInfo2 != null) {
                                            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo2.A03;
                                            if (genericAdminMessageExtensibleData != null) {
                                                MentorshipProgramLeavePromptProperties mentorshipProgramLeavePromptProperties = (MentorshipProgramLeavePromptProperties) genericAdminMessageExtensibleData;
                                                if (mentorshipProgramLeavePromptProperties == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                strA13 = C18O.A0f(context, Integer.valueOf(mentorshipProgramLeavePromptProperties.A00), 2132025672);
                                            }
                                            str = genericAdminMessageInfo2.A09;
                                            if (!"MESSENGER_THREAD_RESURRECTION_NOTICE".equals(str)) {
                                                strA133 = AbstractC93734aB.A13(message);
                                                if (strA133 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                spannableStringBuilder.append((CharSequence) strA133);
                                                spannableStringBuilder.append((CharSequence) " ");
                                                spannableStringBuilder.append((CharSequence) resources.getString(2132025085));
                                                c1931799k = new C1931799k(2, resources, interfaceC187048r6, g1c);
                                            } else if ("INSTANT_GAME_BOT_MESSAGE_SUBSCRIPTION_MANAGEMENT".equals(str)) {
                                                int iB7S2 = interfaceC187048r6.B0P().B7S();
                                                String strA135 = AbstractC93734aB.A13(message);
                                                if (strA135 == null) {
                                                    strA135 = "";
                                                }
                                                c0dk.A03(strA135);
                                                c0dk.A03(" ");
                                                EOH eoh = new EOH(c181488gO, g1c, 3);
                                                spannableString = new SpannableString(resources.getString(genericAdminMessageInfo2.A06 == C0RG.A00 ? 2132018102 : 2132018104));
                                                spannableString.setSpan(eoh, 0, spannableString.length(), 33);
                                                spannableString.setSpan(new ForegroundColorSpan(iB7S2), 0, spannableString.length(), 18);
                                                c0dk.A03(spannableString);
                                                pair = new Pair(c0dk.A00(), true);
                                                charSequence = (CharSequence) pair.first;
                                            } else {
                                                if ("RTC_PAGE_CALLBACK".equals(str)) {
                                                    ((C208569vd) C273418w.A0D(c30410ELx.A00)).A00();
                                                    String strA136 = AbstractC93734aB.A13(message);
                                                    spannableStringA00 = spannableStringBuilder;
                                                    if (!TextUtils.isEmpty(strA136)) {
                                                        spannableStringBuilder.append((CharSequence) strA136);
                                                        spannableStringA00 = spannableStringBuilder;
                                                    }
                                                }
                                                charSequence = spannableStringA00;
                                            }
                                        }
                                        strA132 = AbstractC93734aB.A13(message);
                                        if (!Platform.stringIsNullOrEmpty(strA132)) {
                                            c0dk.A03(strA132);
                                        }
                                        AbstractC165627oS.A0y(c30410ELx.A01).A7c(spannableStringBuilder, dimensionPixelSize);
                                        spannableStringA00 = spannableStringBuilder;
                                        charSequence = spannableStringA00;
                                    } else if (genericAdminMessageInfo2 != null) {
                                        str = genericAdminMessageInfo2.A09;
                                        if (!"MESSENGER_THREAD_RESURRECTION_NOTICE".equals(str)) {
                                        }
                                    } else {
                                        strA132 = AbstractC93734aB.A13(message);
                                        if (!Platform.stringIsNullOrEmpty(strA132)) {
                                        }
                                        AbstractC165627oS.A0y(c30410ELx.A01).A7c(spannableStringBuilder, dimensionPixelSize);
                                        spannableStringA00 = spannableStringBuilder;
                                        charSequence = spannableStringA00;
                                    }
                                    C30410ELx.A00(resources, c0dk, interfaceC187048r6, message, c30410ELx, strA13);
                                    charSequence = spannableStringBuilder;
                                }
                                spannableStringBuilder.setSpan(c1931799k, strA133.length() + 1, spannableStringBuilder.length(), 33);
                                pair = new Pair(spannableStringBuilder, true);
                                charSequence = (CharSequence) pair.first;
                            }
                        }
                    }
                    spannableStringA00 = c0dk.A00();
                    charSequence = spannableStringA00;
                }
            }
            C24750yX.A0G(charSequence, 1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (C2A7.A0q(message)) {
                c30410ELx.A03.get();
                if (C2A7.A0B(fbUserSession, message)) {
                    sbA0k.append(resourcesA0F.getString(2132035636));
                }
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            if (C2A7.A0k(message)) {
                sbA0k2.append(resourcesA0F.getString(2132029068));
            }
            String strA033 = C24750yX.A03(sbA0k2);
            length = strA033.length();
            int iBOV = length != 0 ? 0 : interfaceC187048r6.BOV();
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            if (C2A7.A0k(message)) {
                drawableA01 = null;
            } else {
                sbA0k3.append(resourcesA0F.getString(2132029069));
                drawableA01 = ((C45801zo) C273418w.A0D(c30410ELx.A02)).A01(C01892.msgr_lock_privacy, interfaceC187048r6.BOW());
            }
            C26u c26uA01 = C26D.A01(c41681s6, null, C01942._name_removed__res_0x7f1f0011);
            Integer num3 = c181488gO.A0E;
            C24750yX.A0B(num3);
            AbstractC22354AkF.A1H(c26uA01, c41681s6, C30408ELs.class, "AdminMessageItemComponent", c30410ELx.A01(message, capabilities, num3) ? -1351902487 : 1416678012);
            c26uA01.A2U();
            c26uA01.A2P(A05(fbUserSession, immutableListM412of, z));
            C2HE c2heA053 = C2H9.A05(c41681s6, 0);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            c2heA053.A1s(anonymousClass277, 56.0f);
            c2heA053.A2S();
            c2heA053.A2t(false);
            c2heA053.A2q(charSequence);
            c2heA053.A2W();
            InterfaceC187048r6.A00(interfaceC187048r6, c2heA053);
            AbstractC165617oR.A1R(c2heA053, interfaceC187048r6.BOW());
            c2heA053.A2A("admin_message_text");
            c2heA053.A2s(true);
            c26uA01.A2O(c2heA053);
            strA03 = C24750yX.A03(sbA0k);
            if (AbstractC29281Ij.A0A(strA03)) {
                c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A1s(anonymousClass277, 56.0f);
                c2heA05.A2S();
                c2heA05.A2t(false);
                c2heA05.A2q(strA03);
                c2heA05.A2W();
                InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
                AbstractC165617oR.A1R(c2heA05, interfaceC187048r6.BOW());
                c2heA05.A2A("admin_message_subtext");
                c2heA05.A0s(4.0f);
            } else {
                c2heA05 = null;
            }
            c26uA01.A2O(c2heA05);
            if (length != 0) {
                c2heA052 = null;
            } else {
                c2heA052 = C2H9.A05(c41681s6, 0);
                c2heA052.A1s(anonymousClass277, 56.0f);
                c2heA052.A2S();
                c2heA052.A2t(false);
                c2heA052.A2q(strA033);
                c2heA052.A2o(C29T.A05);
                InterfaceC187048r6.A00(interfaceC187048r6, c2heA052);
                c2heA052.A2A("admin_message_cta_text");
                AbstractC165617oR.A1R(c2heA052, iBOV);
                c2heA052.A16(C01903.orca_admin_message_cta_selector);
                c2heA052.A1t(anonymousClass277, 4.0f);
                c2heA052.A0x(2.0f);
                c2heA052.A0s(4.0f);
                c2heA052.A0C();
            }
            c26uA01.A2O(c2heA052);
            strA032 = C24750yX.A03(sbA0k3);
            if (AbstractC29281Ij.A0A(strA032)) {
                c195059IcA05 = C197029Pv.A05(c41681s6, C01942._name_removed__res_0x7f1f0013);
                C2HE c2heA054 = C2H9.A05(c41681s6, 0);
                c2heA054.A1s(anonymousClass277, 56.0f);
                c2heA054.A2S();
                c2heA054.A1s(AnonymousClass277.LEFT, 0.0f);
                c2heA054.A1s(AnonymousClass277.RIGHT, 0.0f);
                c2heA054.A2q(strA032);
                AbstractC165617oR.A1R(c2heA054, interfaceC187048r6.BOW());
                c2heA054.A2W();
                InterfaceC187048r6.A00(interfaceC187048r6, c2heA054);
                c195059IcA05.A00.A02 = c2heA054.A2N();
                c195059IcA05.A02.set(0);
                c195059IcA05.A00.A01 = drawableA01;
                c195059IcA05.A0s(4.0f);
            } else {
                c195059IcA05 = null;
            }
            c26uA01.A2O(c195059IcA05);
            c26uA01.A2A("admin_message");
            return c26uA01.A00;
        }
        i = R.attr._name_removed__res_0x7f040050;
        int iA03 = C0DE.A03(context, i, 0);
        if (iA03 != 0) {
            c0dk.A05(new ImageSpan(context, iA03), 33);
            c0dk.A03("\u00a0");
            c0dk.A01();
            c0dk.A03("\u00a0");
        }
        if (c2a9A04 != C2A9.A08) {
            C33948Fyh c33948Fyh2 = new C33948Fyh(g1c);
            SpannableString spannableString22 = new SpannableString(AbstractC10760Rg.A0M(AbstractC93734aB.A13(message), ' '));
            SpannableString spannableString32 = new SpannableString(context.getResources().getString(2132020269));
            spannableString32.setSpan(new EOF(c33948Fyh2, 3), 0, spannableString32.length(), 33);
            spannableString32.setSpan(new ForegroundColorSpan(color), 0, spannableString32.length(), 18);
            CharSequence charSequenceConcat2 = TextUtils.concat(spannableString22, spannableString32);
            C24750yX.A0C(charSequenceConcat2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            charSequence = charSequenceConcat2;
        }
        C24750yX.A0G(charSequence, 1);
        StringBuilder sbA0k4 = AnonymousClass001.A0k();
        if (C2A7.A0q(message)) {
        }
        StringBuilder sbA0k22 = AnonymousClass001.A0k();
        if (C2A7.A0k(message)) {
        }
        String strA0332 = C24750yX.A03(sbA0k22);
        length = strA0332.length();
        if (length != 0) {
        }
        StringBuilder sbA0k32 = AnonymousClass001.A0k();
        if (C2A7.A0k(message)) {
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, C01942._name_removed__res_0x7f1f0011);
        Integer num32 = c181488gO.A0E;
        C24750yX.A0B(num32);
        AbstractC22354AkF.A1H(c26uA012, c41681s6, C30408ELs.class, "AdminMessageItemComponent", c30410ELx.A01(message, capabilities, num32) ? -1351902487 : 1416678012);
        c26uA012.A2U();
        c26uA012.A2P(A05(fbUserSession, immutableListM412of, z));
        C2HE c2heA0532 = C2H9.A05(c41681s6, 0);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        c2heA0532.A1s(anonymousClass2772, 56.0f);
        c2heA0532.A2S();
        c2heA0532.A2t(false);
        c2heA0532.A2q(charSequence);
        c2heA0532.A2W();
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA0532);
        AbstractC165617oR.A1R(c2heA0532, interfaceC187048r6.BOW());
        c2heA0532.A2A("admin_message_text");
        c2heA0532.A2s(true);
        c26uA012.A2O(c2heA0532);
        strA03 = C24750yX.A03(sbA0k4);
        if (AbstractC29281Ij.A0A(strA03)) {
        }
        c26uA012.A2O(c2heA05);
        if (length != 0) {
        }
        c26uA012.A2O(c2heA052);
        strA032 = C24750yX.A03(sbA0k32);
        if (AbstractC29281Ij.A0A(strA032)) {
        }
        c26uA012.A2O(c195059IcA05);
        c26uA012.A2A("admin_message");
        return c26uA012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A00, this.A03, this.A01};
    }
}
