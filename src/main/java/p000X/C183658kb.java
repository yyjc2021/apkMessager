package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyAdIdPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyAdTypePlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyTypePlatformMetadata;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserPhoneNumber;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8kb */
/* loaded from: classes5.dex */
public final class C183658kb {
    public final AtomicReference A01 = new AtomicReference(null);
    public final AtomicReference A00 = new AtomicReference(null);
    public final C273418w A02 = C273518x.A00(16469);

    /* JADX WARN: Removed duplicated region for block: B:191:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0016 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A00(Context context, C58462jc c58462jc, ImmutableList immutableList) {
        String strA07;
        String strA03;
        C2L6 c2l6;
        C8Y3 c8y3;
        Integer numValueOf;
        Integer numValueOf2;
        HT4 ht4A0J;
        int i;
        User user = (User) AbstractC272018e.A05(66265);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            QuickReplyItem quickReplyItem = (QuickReplyItem) it.next();
            C8Y2 c8y2 = C8Y2.USER_PHONE_NUMBER;
            C8Y2 c8y22 = quickReplyItem.A02;
            if (c8y2 == c8y22) {
                UserPhoneNumber userPhoneNumberA03 = user.A03();
                if (userPhoneNumberA03 != null) {
                    strA07 = userPhoneNumberA03.A04;
                    if (strA07 == null) {
                        C38941mF c38941mF = C38941mF.A00;
                        C2L6 c2l62 = new C2L6(c38941mF);
                        C2L6 c2l63 = new C2L6(c38941mF);
                        c2l63.A0r("payload", strA07);
                        c2l63.A0r(TraceFieldType.ContentType, c8y22.toString());
                        c2l62.A0i(c2l63, "quick_reply");
                        strA03 = C24750yX.A03(c2l62);
                        String str = quickReplyItem.A0A;
                        if (str != null) {
                            try {
                                AbstractC38141kx abstractC38141kx = (AbstractC38141kx) C37991kY.A00().A0S(str, C2L6.class);
                                if (abstractC38141kx != null && abstractC38141kx.A0d("quick_reply") && (c2l6 = (C2L6) abstractC38141kx.A0G("quick_reply")) != null) {
                                    c2l6.A0r("payload", strA07);
                                    strA03 = C24750yX.A03(abstractC38141kx);
                                }
                            } catch (IOException e) {
                                C18960nH.A0H("QuickReplyDataUtil", "quickReplyItem.payload is not valid json", e);
                            }
                        }
                        c8y3 = new C8Y3();
                        c8y3.A00(quickReplyItem);
                        c8y3.A0B = strA07;
                        c8y3.A0A = strA03;
                    }
                }
            } else if (C8Y2.USER_EMAIL == c8y22) {
                strA07 = user.A07();
                if (strA07 == null) {
                }
            } else if (C8Y2.USER_BIRTHDAY == c8y22) {
                int i2 = user.A0B;
                int i3 = user.A0C;
                int i4 = user.A0D;
                if (i2 != 0 && i3 != 0 && i4 != 0) {
                    if ("US".equals(user.A16)) {
                        numValueOf = Integer.valueOf(i3);
                        numValueOf2 = Integer.valueOf(i2);
                    } else {
                        numValueOf = Integer.valueOf(i2);
                        numValueOf2 = Integer.valueOf(i3);
                    }
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d/%d/%d", numValueOf, numValueOf2, Integer.valueOf(i4));
                    C2L6 c2l6A0v = AbstractC93734aB.A0v();
                    c2l6A0v.A0n("day", i2);
                    c2l6A0v.A0n("month", i3);
                    c2l6A0v.A0n("year", i4);
                    c8y3 = new C8Y3();
                    c8y3.A00(quickReplyItem);
                    c8y3.A0B = strLocaleSafe;
                    strA03 = c2l6A0v.toString();
                    c8y3.A0A = strA03;
                }
            } else if (C8Y2.USER_ZIP_CODE == c8y22) {
                strA03 = user.A1X;
                if (strA03 == null || AbstractC18130li.A0Q(strA03)) {
                    if (c58462jc != null && (ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 2108978820, -1365668729)) != null) {
                        i = -129639349;
                        strA03 = ht4A0J.A0t(i);
                    }
                    if (strA03 == null) {
                        if (!AbstractC18130li.A0Q(strA03)) {
                            c8y3 = new C8Y3();
                            c8y3.A00(quickReplyItem);
                            c8y3.A0B = strA03;
                            c8y3.A0A = strA03;
                        }
                    }
                } else if (!AbstractC18130li.A0Q(strA03)) {
                }
            } else if (C8Y2.USER_STATE == c8y22) {
                strA03 = user.A1a;
                if (strA03 == null || AbstractC18130li.A0Q(strA03)) {
                    if (c58462jc != null && (ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 2108978820, -1365668729)) != null) {
                        i = 109757585;
                        strA03 = ht4A0J.A0t(i);
                    }
                    if (strA03 == null) {
                    }
                } else if (!AbstractC18130li.A0Q(strA03)) {
                }
            } else {
                if (C8Y2.BIC_OPT_IN == c8y22) {
                    String string = quickReplyItem.A0B;
                    if (context != null) {
                        AbstractC165627oS.A0L().A02();
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36313570535218563L);
                        String str2 = quickReplyItem.A0A;
                        if (str2 != null && zA1X) {
                            int iA08 = AbstractC18130li.A08(str2, "\"payload\":\"", 0, false) + 11;
                            if (C24750yX.areEqual(AbstractC12100Xa.A0W(C18O.A0w(C24750yX.A05(str2, iA08, AbstractC18130li.A08(str2, "\",\"", iA08, false)), "::", 0)), ConstantsKt.CAMERA_ID_BACK)) {
                                string = context.getString(2132019630);
                            }
                        }
                    }
                    c8y3 = new C8Y3();
                    c8y3.A00(quickReplyItem);
                    c8y3.A0B = string;
                    c8y3.A0A = quickReplyItem.A0A;
                }
                builder.add((Object) quickReplyItem);
            }
            quickReplyItem = new QuickReplyItem(c8y3);
            builder.add((Object) quickReplyItem);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    @NeverInline
    public static final String A01(Message message) {
        String str;
        EnumC113895Vy enumC113895Vy = EnumC113895Vy.A02;
        ImmutableMap immutableMap = message.A1D;
        C24750yX.A0C(immutableMap);
        QuickReplyAdIdPlatformMetadata quickReplyAdIdPlatformMetadata = (QuickReplyAdIdPlatformMetadata) AbstractC126755xw.A01(enumC113895Vy, immutableMap);
        if (quickReplyAdIdPlatformMetadata == null || (str = quickReplyAdIdPlatformMetadata.A00) == null) {
            return null;
        }
        return AbstractC18140lj.A0Y(str, "\"", "");
    }

    @NeverInline
    public static final String A02(Message message) {
        EnumC113895Vy enumC113895Vy = EnumC113895Vy.A03;
        ImmutableMap immutableMap = message.A1D;
        C24750yX.A0C(immutableMap);
        QuickReplyAdTypePlatformMetadata quickReplyAdTypePlatformMetadata = (QuickReplyAdTypePlatformMetadata) AbstractC126755xw.A01(enumC113895Vy, immutableMap);
        if (quickReplyAdTypePlatformMetadata != null) {
            return quickReplyAdTypePlatformMetadata.A00;
        }
        return null;
    }

    public final C137466cK A03(Context context, FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        EnumC113895Vy enumC113895Vy = EnumC113895Vy.A0B;
        ImmutableMap immutableMap = message.A1D;
        C24750yX.A0C(immutableMap);
        QuickRepliesPlatformMetadata quickRepliesPlatformMetadata = (QuickRepliesPlatformMetadata) AbstractC126755xw.A01(enumC113895Vy, immutableMap);
        ImmutableList immutableListA00 = null;
        if (quickRepliesPlatformMetadata != null) {
            ImmutableList immutableList = quickRepliesPlatformMetadata.A00;
            C24750yX.A0B(immutableList);
            immutableListA00 = A00(context, null, immutableList);
        }
        return new C137466cK(message.A0V, immutableListA00);
    }

    public final boolean A04(Message message) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C24750yX.A0G(message, 0);
        if (!C2A7.A0H(message) || C2A7.A0D(message) || C2A7.A0c(message)) {
            return false;
        }
        if (((C8ZM) C272118f.A01(67624)).A00(message) || C2A7.A0M(message)) {
            return false;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || !ImmutableSet.A07(2000, Integer.valueOf(SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE), Integer.valueOf(SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE), 2009, 3007, Integer.valueOf(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS), new Integer[0]).contains(Integer.valueOf(c118275hOA0y.getIntValue(1208616083)));
    }

    public final boolean A05(Message message) {
        EnumC113895Vy enumC113895Vy = EnumC113895Vy.A0C;
        ImmutableMap immutableMap = message.A1D;
        C24750yX.A0C(immutableMap);
        QuickReplyTypePlatformMetadata quickReplyTypePlatformMetadata = (QuickReplyTypePlatformMetadata) AbstractC126755xw.A01(enumC113895Vy, immutableMap);
        if ((quickReplyTypePlatformMetadata != null ? quickReplyTypePlatformMetadata.A00 : null) == null) {
            return false;
        }
        String str = quickReplyTypePlatformMetadata.A00;
        C24750yX.A0B(str);
        String lowerCase = str.toLowerCase(((C1D3) this.A02.A00.get()).A04());
        C24750yX.A0C(lowerCase);
        return AbstractC18130li.A0V(lowerCase, "vertical", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A06(Message message, ThreadSummary threadSummary) {
        boolean z;
        C19p c19p = (C19p) C272118f.A01(66011);
        C273418w c273418wA02 = AbstractC29061Hl.A02(c19p.A02(), 67616);
        C273418w c273418wA00 = C273518x.A00(16759);
        if (threadSummary != null) {
            z = C24750yX.areEqual(threadSummary.A0i, message.A0V);
        }
        if (z) {
            C1GT.A00(this.A01, null, Boolean.valueOf(C2P5.A0H(threadSummary)));
        }
        AtomicReference atomicReference = this.A00;
        String str = message.A1f;
        C1GT.A00(atomicReference, null, str);
        if (!A04(message)) {
            return false;
        }
        c273418wA00.A00.get();
        if (C2A7.A0B(c19p.A02(), message) || !z || threadSummary.A0i.A06 != C2M9.A0M) {
            return false;
        }
        C0M4 c0m4 = c273418wA02.A00;
        C96Q c96q = (C96Q) c0m4.get();
        if (str != null && str.equals(atomicReference.get())) {
            boolean z2 = ((double) (C18P.A0P().now() - message.A05)) < c96q.A00;
            Boolean bool = (Boolean) this.A01.get();
            if (!z2 && (bool == null || !bool.booleanValue())) {
                return false;
            }
        }
        return ((C96Q) c0m4.get()).A01;
    }
}
