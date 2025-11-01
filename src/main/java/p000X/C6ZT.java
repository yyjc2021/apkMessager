package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.plugins.defaults.longClickOutside.LongPressThemePicker;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6ZT */
/* loaded from: classes4.dex */
public final class C6ZT {
    public final C6ZR A00;

    public C6ZT(C6ZR c6zr) {
        this.A00 = c6zr;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00bb A[Catch: all -> 0x011f, TRY_LEAVE, TryCatch #4 {all -> 0x011f, blocks: (B:81:0x0014, B:83:0x0018, B:107:0x00b2, B:104:0x00a6, B:140:0x0117, B:141:0x011a, B:108:0x00b5, B:110:0x00bb, B:133:0x0105, B:137:0x010c, B:84:0x0027, B:86:0x002f, B:96:0x004d, B:98:0x0068, B:99:0x009c, B:95:0x004a, B:87:0x0034, B:89:0x003a, B:91:0x003e, B:92:0x0043, B:101:0x00a0, B:102:0x00a4, B:111:0x00c4, B:113:0x00cf, B:116:0x00d8, B:127:0x00f0, B:129:0x00f4, B:132:0x0103, B:131:0x00fc, B:135:0x010a), top: B:153:0x0014, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x004a A[Catch: Exception -> 0x009f, all -> 0x00a5, TryCatch #0 {Exception -> 0x009f, blocks: (B:84:0x0027, B:86:0x002f, B:96:0x004d, B:98:0x0068, B:99:0x009c, B:95:0x004a, B:87:0x0034, B:89:0x003a, B:91:0x003e, B:92:0x0043), top: B:147:0x0027, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C208999wX A00(InterfaceC187048r6 interfaceC187048r6, EnumC181448gJ enumC181448gJ, Capabilities capabilities) {
        long j;
        int i;
        int iOrdinal;
        boolean zA00;
        Boolean bool;
        Object obj;
        C6ZS c6zs = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c6zs.A06;
        c1ye.A05("messaging.threadview.messagelistlongclickoutside.MessageListLongClickOutsideInterfaceSpec", "onLongClickOutsideMessage");
        C208999wX c208999wX = null;
        try {
            if (c6zs.A01 != null) {
                if (c6zs.A01 != C1Y5.A03) {
                }
                return c208999wX;
            }
            atomicIntegerA15.getAndIncrement();
            String strA00 = AbstractC165597oP.A00(482);
            c1ye.A02("messaging.threadview.defaults.longClickOutside.LongPressThemePicker");
            try {
                try {
                    Boolean boolBZU = c6zs.A05.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        zA00 = (C8ZS.A00 != i2 || (bool = C8ZS.A01) == null) ? C8ZS.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c6zs.A04;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(67388);
                        if (C18N.A1X(C1CO.A08(), 36312513971033349L)) {
                            Context context = c6zs.A02;
                            C0X0 c0x0 = c6zs.A03;
                            C24750yX.A0J(context, c0x0);
                            LongPressThemePicker longPressThemePicker = new LongPressThemePicker();
                            longPressThemePicker.A01 = fbUserSession;
                            longPressThemePicker.A00 = c0x0;
                            longPressThemePicker.A02 = C273318u.A00(69174);
                            longPressThemePicker.A03 = C273318u.A01(context, 66203);
                            longPressThemePicker.A04 = (GSY) C272118f.A01(100075);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c6zs.A00 = longPressThemePicker;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c6zs.A01 = obj;
                        C18P.A17(c1ye);
                        if (c6zs.A01 != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadview.defaults.longClickOutside.LongPressThemePicker", "onLongClickOutsideMessage");
                            try {
                                try {
                                    LongPressThemePicker longPressThemePicker2 = c6zs.A00;
                                    C18P.A1I(capabilities, interfaceC187048r6);
                                    ThreadKey threadKeyBIw = interfaceC187048r6.BIw();
                                    if (threadKeyBIw != null && capabilities.A00(6) && enumC181448gJ != null && ((iOrdinal = enumC181448gJ.ordinal()) == 0 || iOrdinal == 15 || iOrdinal == 22 || iOrdinal == 11 || iOrdinal == 13)) {
                                        c208999wX = longPressThemePicker2.A06;
                                        if (c208999wX == null || !threadKeyBIw.equals(longPressThemePicker2.A05)) {
                                            c208999wX = new C208999wX(interfaceC187048r6, threadKeyBIw, longPressThemePicker2);
                                            longPressThemePicker2.A06 = c208999wX;
                                        }
                                        longPressThemePicker2.A05 = threadKeyBIw;
                                    }
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        }
                        return c208999wX;
                    }
                } catch (Exception e2) {
                    c6zs.A01 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
