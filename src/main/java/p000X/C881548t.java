package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: X.48t */
/* loaded from: classes3.dex */
public final class C881548t {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(final C4KG c4kg, final C881548t c881548t, final ImmutableList immutableList, ImmutableList immutableList2, final SettableFuture settableFuture, boolean z) {
        boolean z2;
        Integer num;
        Integer num2;
        EnumC55002cn enumC55002cn;
        Long l;
        Long l2;
        String str;
        String str2;
        C54982cl c54982cl;
        boolean z3 = false;
        if (immutableList2 != null) {
            z2 = immutableList2.isEmpty();
        }
        AbstractC31411Sq.A00().Bxq(c4kg.A0B, !z2);
        if (z2) {
            C18960nH.A0E("MsysNotPresentedNotificationToMessageTranslator", "Invalid user list");
            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c881548t.A05)).ACl("Invalid user list", 111688800);
            interfaceC09250JqACl.A8d("from_server", z);
            interfaceC09250JqACl.A8b("notif_render_type", c4kg.A01);
            interfaceC09250JqACl.A8b("notif_type", c4kg.A02);
            interfaceC09250JqACl.A8d("is_silent_push", false);
            interfaceC09250JqACl.A8d("is_ephemeral", c4kg.A0D);
            interfaceC09250JqACl.A8d("is_mention", c4kg.A0G);
            interfaceC09250JqACl.A8d("is_group", c4kg.A0E);
            interfaceC09250JqACl.A8d("is_interop", c4kg.A0F);
            interfaceC09250JqACl.A8d("is_direct_rendering", c4kg.A0C);
            C4QI c4qi = c4kg.A03;
            if (c4qi != null && c4qi.A06 != null) {
                z3 = true;
            }
            interfaceC09250JqACl.A8d("has_attachment", z3);
            interfaceC09250JqACl.report();
            if (z || !C18N.A1X(C1CO.A03(), 72342423384630024L)) {
                settableFuture.setException(AnonymousClass001.A0P("Invalid user list"));
                return;
            } else {
                C475527g c475527g = (C475527g) C273418w.A0D(c881548t.A03);
                C1E6.A0E(new C4LW() { // from class: X.4XE
                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        C24750yX.A0G(th, 0);
                        settableFuture.setException(th);
                    }

                    @Override // p000X.C4LW
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        C881548t c881548t2 = c881548t;
                        ImmutableList immutableList3 = immutableList;
                        C881548t.A00(c4kg, c881548t2, immutableList3, (ImmutableList) obj, settableFuture, true);
                    }
                }, C475527g.A02(c475527g, (InterfaceC90764Lk) c475527g.A06.get(), immutableList, LocationComponentOptions.STALE_STATE_DELAY_MS), (Executor) C272118f.A01(16414));
                return;
            }
        }
        User user = (User) immutableList2.get(0);
        C24750yX.A0F(user);
        Long l3 = c4kg.A06;
        if (l3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        long jLongValue = l3.longValue();
        Long l4 = c4kg.A07;
        if (l4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        long jLongValue2 = l4.longValue();
        long j = c4kg.A00;
        boolean z4 = c4kg.A0D;
        String str3 = c4kg.A0A;
        long j2 = c4kg.A01;
        long j3 = j2 == 2 ? -1 : 0;
        String str4 = c4kg.A09;
        boolean z5 = j2 == 13;
        boolean z6 = c4kg.A0F;
        C4QI c4qi2 = c4kg.A03;
        if (c4qi2 != null) {
            num = c4qi2.A02;
            num2 = c4qi2.A03;
        } else {
            num = null;
            num2 = null;
        }
        String str5 = c4kg.A0B;
        String string = z4 ? c881548t.A00.getResources().getString(2132034601) : c4kg.A08;
        ThreadKey threadKeyA0C = z6 ? ThreadKey.A0C(jLongValue2) : c4kg.A0E ? ThreadKey.A01(jLongValue2) : ThreadKey.A02(jLongValue2);
        C24750yX.A0F(threadKeyA0C);
        C5Yc c5YcA00 = AnonymousClass462.A00(c4qi2 != null ? c4qi2.A04 : null);
        C4QI c4qi3 = c4kg.A03;
        Attachment attachment = null;
        if (c4qi3 != null) {
            Integer num3 = c4qi3.A04;
            if (num3 == null) {
                enumC55002cn = EnumC55002cn.NONE;
                if (enumC55002cn != EnumC55002cn.NONE && (l = c4qi3.A06) != null && (l2 = c4kg.A05) != null && (str = c4qi3.A0C) != null && (str2 = c4qi3.A0D) != null) {
                    long jLongValue3 = l.longValue();
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        FbUserSession fbUserSession = c881548t.A01;
                        C4A5 c4a5A03 = C1CO.A03();
                        String str6 = ((FbUserSessionImpl) fbUserSession).A02;
                        if (((MobileConfigUnsafeContext) c4a5A03).Ac4(72343209363580633L)) {
                            C9HM c9hm = new C9HM(str6, jLongValue3);
                            C189428w8 c189428w8 = C189428w8.A00;
                            if (!c189428w8.A02(c9hm)) {
                                Boolean bool = c4qi3.A01;
                                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                                Long l5 = c4kg.A05;
                                String str7 = c4qi3.A0E;
                                String str8 = c4qi3.A0F;
                                if (str8 == null) {
                                    str8 = str2;
                                }
                                Long l6 = c4qi3.A07;
                                String str9 = c4qi3.A0J;
                                String str10 = c4qi3.A0G;
                                Long l7 = c4qi3.A08;
                                String str11 = c4qi3.A0I;
                                Long l8 = c4qi3.A09;
                                String str12 = c4qi3.A0H;
                                Boolean bool2 = c4qi3.A00;
                                C51763P0z c51763P0zA00 = AbstractC53009Pxm.A00(c4qi3.A05, l5, l6, l7, l8, str7, str8, str9, str10, str11, str12, str2, iIntValue, zBooleanValue, bool2 != null ? bool2.booleanValue() : false);
                                if (c51763P0zA00 != null) {
                                    c189428w8.A01(c9hm, c51763P0zA00);
                                }
                            }
                        }
                    }
                    c54982cl = new C54982cl(String.valueOf(l), String.valueOf(l2));
                    c54982cl.A04 = enumC55002cn;
                    c54982cl.A0K = str2;
                    c881548t.A02.A00.get();
                    if (C82903su.A01(new Attachment(c54982cl))) {
                        String string2 = ((C123075qq) c881548t.A04.A00.get()).A01(C0RG.A01, str, c4qi3.A0B, l.longValue()).toString();
                        C24750yX.A0C(string2);
                        ImageUrl imageUrl = new ImageUrl(0, string2, 0);
                        HashMap map = new HashMap();
                        map.put(C2d6.A02, imageUrl);
                        map.put(C2d6.A03, imageUrl);
                        map.put(C2d6.A05, imageUrl);
                        map.put(C2d6.A04, imageUrl);
                        c54982cl.A07 = new ImageData(new AttachmentImageMap(null, map), null, C2d9.NONQUICKCAM, "", "", -1, -1, false);
                    }
                    attachment = new Attachment(c54982cl);
                }
            } else {
                int iIntValue2 = num3.intValue();
                if (iIntValue2 >= 0) {
                    EnumC55002cn[] enumC55002cnArr = EnumC55002cn.A00;
                    enumC55002cn = iIntValue2 < enumC55002cnArr.length ? enumC55002cnArr[iIntValue2] : EnumC55002cn.NONE;
                    if (enumC55002cn == null) {
                    }
                    if (enumC55002cn != EnumC55002cn.NONE) {
                        long jLongValue32 = l.longValue();
                        if (num3 != null) {
                        }
                        c54982cl = new C54982cl(String.valueOf(l), String.valueOf(l2));
                        c54982cl.A04 = enumC55002cn;
                        c54982cl.A0K = str2;
                        c881548t.A02.A00.get();
                        if (C82903su.A01(new Attachment(c54982cl))) {
                        }
                        attachment = new Attachment(c54982cl);
                    }
                }
            }
        }
        C5QF c5qf = new C5QF();
        C79113lz c79113lz = new C79113lz();
        c79113lz.A0A = user.A0n;
        c79113lz.A0E = user.A0a.displayName;
        c79113lz.A01(Long.valueOf(user.A0N));
        c79113lz.A02(Long.valueOf(user.A0O));
        c79113lz.A07 = jLongValue;
        c5qf.A0L = c79113lz.A00();
        c5qf.A0A(new SecretString(string));
        c5qf.A0V = threadKeyA0C;
        c5qf.A05 = j;
        c5qf.A0D(str3);
        c5qf.A1q = str5;
        c5qf.A0F(attachment == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) attachment));
        c5qf.A28 = z4;
        c5qf.A06 = j3;
        c5qf.A0C = c5YcA00;
        c5qf.A1p = str4;
        c5qf.A1E = Boolean.valueOf(z5);
        c5qf.A1K = num;
        c5qf.A1L = num2;
        settableFuture.set(new Message(c5qf));
    }
}
