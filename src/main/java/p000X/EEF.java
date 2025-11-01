package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.growth.messaging.fbentrypoint.plugins.toolbarbutton.stories.storiesfbbutton.StoriesFbButtonImplementation;
import com.facebook.messaging.highlightstab.activenow.plugins.buttons.entrypointstoriestab.ActiveNowButtonStoriesTab;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.plugins.tabtoolbarbutton.atstoolbarbutton.atsbutton.PersistentATSTabButtonImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EEF implements InterfaceC89354Es {
    public StoriesFbButtonImplementation A01;
    public ActiveNowButtonStoriesTab A02;
    public PersistentATSTabButtonImplementation A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Context A07;
    public final C0X0 A08;
    public final FbUserSession A09;
    public final InterfaceC875145m A0B;
    public final InterfaceC883249o A0C;
    public final MultiSelectBroadcastReceiver$BulkActionsConfig A0E;
    public final MigColorScheme A0F;
    public final C33901cz A0G;
    public final C4H2 A0A = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0D = C1YE.A01;

    @NeverInline
    public EEF(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, InterfaceC883249o interfaceC883249o, MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, MigColorScheme migColorScheme, C33901cz c33901cz) {
        this.A07 = context;
        this.A09 = fbUserSession;
        this.A08 = c0x0;
        this.A0C = interfaceC883249o;
        this.A0B = interfaceC875145m;
        this.A0E = multiSelectBroadcastReceiver$BulkActionsConfig;
        this.A0F = migColorScheme;
        this.A0G = c33901cz;
    }

    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0D;
            c1ye.A02("growth.messaging.fbentrypoint.toolbarbutton.stories.storiesfbbutton.StoriesFbButtonImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0A.BZU("com.facebook.growth.messaging.fbentrypoint.plugins.toolbarbutton.stories.MessagingFbentrypointToolbarbuttonStoriesKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32593FQr.A00;
                        if (i2 != i || (bool = AbstractC32593FQr.A01) == null) {
                            if (AbstractC32593FQr.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("growth.messaging.fbentrypoint.toolbarbutton.stories.MessagingFbentrypointToolbarbuttonStoriesKillSwitch");
                                try {
                                    try {
                                        AbstractC32593FQr.A01 = C18P.A0b(C1CO.A08(), 36317882678129861L);
                                        AbstractC32593FQr.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC32593FQr.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        this.A01 = new StoriesFbButtonImplementation(this.A09, this.A07);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A04 = obj;
                } catch (Exception e2) {
                    this.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0068, all -> 0x006e, TryCatch #0 {Exception -> 0x0068, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0047, B:21:0x0056, B:22:0x0065, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:34:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A05 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0D;
            c1ye.A02("messaging.highlightstab.activenow.buttons.entrypointstoriestab.ActiveNowButtonStoriesTab");
            try {
                try {
                    Boolean boolBZU = this.A0A.BZU("com.facebook.messaging.highlightstab.activenow.plugins.buttons.HighlightstabActivenowButtonsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC45321yx.A00 != i || (bool = AbstractC45321yx.A01) == null) ? AbstractC45321yx.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = this.A0G;
                        FbUserSession fbUserSession = this.A09;
                        C24750yX.A0H(c33901cz, 1, fbUserSession);
                        if (c33901cz.A00.isEmpty() || !C18N.A1X(C1CO.A03(), 72342384729400043L)) {
                            obj = C1Y5.A03;
                        } else {
                            this.A02 = new ActiveNowButtonStoriesTab(this.A07, fbUserSession, this.A0C, this.A0F, c33901cz);
                            obj = C1Y5.A02;
                        }
                        this.A05 = obj;
                    }
                } catch (Exception e) {
                    this.A05 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A05 != C1Y5.A03;
    }

    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0D;
            c1ye.A02("messaging.montage.tabtoolbarbutton.atstoolbarbutton.atsbutton.PersistentATSTabButtonImplementation");
            try {
                try {
                    Boolean boolBZU = this.A0A.BZU("com.facebook.messaging.montage.plugins.tabtoolbarbutton.atstoolbarbutton.MontageTabtoolbarbuttonAtstoolbarbuttonKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = FRX.A00;
                        if (i2 != i || (bool = FRX.A01) == null) {
                            if (FRX.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.montage.tabtoolbarbutton.atstoolbarbutton.MontageTabtoolbarbuttonAtstoolbarbuttonKillSwitch");
                                try {
                                    try {
                                        FRX.A01 = C18P.A0b(C1CO.A08(), 36317234137673903L);
                                        FRX.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FRX.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        this.A03 = new PersistentATSTabButtonImplementation(this.A09, this.A07);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A06 = obj;
                } catch (Exception e2) {
                    this.A06 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e0 A[Catch: Exception -> 0x024a, all -> 0x024c, TryCatch #2 {all -> 0x024c, blocks: (B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:141:0x0037, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020e A[Catch: Exception -> 0x024a, all -> 0x024c, TRY_LEAVE, TryCatch #2 {all -> 0x024c, blocks: (B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:141:0x0037, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021d A[Catch: Exception -> 0x024a, all -> 0x024c, TRY_LEAVE, TryCatch #2 {all -> 0x024c, blocks: (B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:141:0x0037, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025c A[Catch: all -> 0x0280, TryCatch #0 {all -> 0x0280, blocks: (B:3:0x0010, B:5:0x0015, B:7:0x001d, B:9:0x0023, B:10:0x0025, B:12:0x002b, B:13:0x002d, B:14:0x002f, B:16:0x0039, B:18:0x005c, B:117:0x024d, B:118:0x0250, B:19:0x005f, B:21:0x0065, B:31:0x00cb, B:32:0x00ce, B:34:0x00d4, B:119:0x0251, B:120:0x0254, B:122:0x025c, B:125:0x0264, B:127:0x026a, B:128:0x026c, B:130:0x0272, B:131:0x0274, B:133:0x0278, B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:139:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0278 A[Catch: all -> 0x0280, LOOP:4: B:120:0x0254->B:133:0x0278, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0280, blocks: (B:3:0x0010, B:5:0x0015, B:7:0x001d, B:9:0x0023, B:10:0x0025, B:12:0x002b, B:13:0x002d, B:14:0x002f, B:16:0x0039, B:18:0x005c, B:117:0x024d, B:118:0x0250, B:19:0x005f, B:21:0x0065, B:31:0x00cb, B:32:0x00ce, B:34:0x00d4, B:119:0x0251, B:120:0x0254, B:122:0x025c, B:125:0x0264, B:127:0x026a, B:128:0x026c, B:130:0x0272, B:131:0x0274, B:133:0x0278, B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:139:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x027c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4 A[Catch: all -> 0x0280, TRY_LEAVE, TryCatch #0 {all -> 0x0280, blocks: (B:3:0x0010, B:5:0x0015, B:7:0x001d, B:9:0x0023, B:10:0x0025, B:12:0x002b, B:13:0x002d, B:14:0x002f, B:16:0x0039, B:18:0x005c, B:117:0x024d, B:118:0x0250, B:19:0x005f, B:21:0x0065, B:31:0x00cb, B:32:0x00ce, B:34:0x00d4, B:119:0x0251, B:120:0x0254, B:122:0x025c, B:125:0x0264, B:127:0x026a, B:128:0x026c, B:130:0x0272, B:131:0x0274, B:133:0x0278, B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:139:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0157 A[Catch: Exception -> 0x024a, all -> 0x024c, TryCatch #2 {all -> 0x024c, blocks: (B:17:0x0041, B:115:0x024b, B:22:0x006d, B:24:0x0089, B:25:0x0093, B:27:0x00a0, B:29:0x00a6, B:111:0x0218, B:112:0x021c, B:30:0x00c6, B:35:0x00dc, B:37:0x00ec, B:39:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0102, B:48:0x0106, B:51:0x010e, B:57:0x0135, B:58:0x013a, B:59:0x013e, B:61:0x0143, B:63:0x0149, B:64:0x0151, B:66:0x0157, B:68:0x0164, B:70:0x016a, B:72:0x016e, B:74:0x0176, B:75:0x0178, B:77:0x0180, B:80:0x0186, B:81:0x018e, B:83:0x0194, B:85:0x019e, B:88:0x01a4, B:89:0x01ac, B:91:0x01b2, B:93:0x01bc, B:94:0x01c0, B:87:0x01a2, B:95:0x01c4, B:79:0x0184, B:97:0x01ce, B:98:0x01da, B:100:0x01e0, B:102:0x01f3, B:103:0x01f7, B:107:0x0201, B:109:0x020e, B:113:0x021d, B:106:0x01ff, B:55:0x011d, B:56:0x012f), top: B:141:0x0037, outer: #0, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    @Override // p000X.InterfaceC89354Es
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List BHh() {
        int size;
        int i;
        String str;
        Context context;
        int i2;
        String string;
        List listA0p;
        String str2;
        ImmutableList immutableList;
        Iterator<E> it;
        List list;
        List list2;
        PicSquare picSquareA04;
        ImmutableList<PicSquareUrlWithSize> immutableList2;
        PicSquareUrlWithSize picSquareUrlWithSize;
        ImmutableList immutableList3;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0D;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "getTabToolbarButtonModel");
        try {
            int i3 = this.A00;
            int i4 = i3;
            if (i3 == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                int i5 = A1N;
                if (A02()) {
                    i5 = A1N + 1;
                }
                int i6 = i5;
                if (A01()) {
                    i6 = i5 + 1;
                }
                this.A00 = i6;
                i4 = i6;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i4);
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("growth.messaging.fbentrypoint.toolbarbutton.stories.storiesfbbutton.StoriesFbButtonImplementation", "getTabToolbarButtonModel");
                    try {
                        StoriesFbButtonImplementation storiesFbButtonImplementation = this.A01;
                        C42301tT c42301tT = (C42301tT) AbstractC29061Hl.A06(storiesFbButtonImplementation.A00, 68111);
                        C45641zY c45641zY = storiesFbButtonImplementation.A01;
                        c45641zY.A02(C2GJ.INBOX_STORIES, c42301tT);
                        arrayListA0u.add(c45641zY.A01(c42301tT));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.montage.tabtoolbarbutton.atstoolbarbutton.atsbutton.PersistentATSTabButtonImplementation", "getTabToolbarButtonModel");
                    PersistentATSTabButtonImplementation persistentATSTabButtonImplementation = this.A03;
                    int iA02 = AbstractC93754aD.A0O().A02(EnumC34141dR.A2n);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_tab_toolbar_ats");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "stories_tab_persistent_ats_click_exposure");
                        c62112rgA0A.Beo();
                    }
                    Context context2 = persistentATSTabButtonImplementation.A00;
                    String string2 = context2.getString(2132018752);
                    if (string2 != null) {
                        Drawable drawable = context2.getDrawable(iA02);
                        if (drawable == null) {
                            throw AnonymousClass001.A0O();
                        }
                        arrayListA0u.add(new C45911zz(null, null, AbstractC45891zx.A00(drawable, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE), null, null, context2.getString(2132018753), string2, "Montage"));
                        C18P.A18(c1ye);
                        if (A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.highlightstab.activenow.buttons.entrypointstoriestab.ActiveNowButtonStoriesTab", "getTabToolbarButtonModel");
                            EKK ekk = this.A02.A00;
                            EK0 ek0 = (EK0) ekk.A08.A02(null, EK0.class);
                            int size2 = (ek0 == null || (immutableList3 = ek0.A00.A00) == null) ? 0 : immutableList3.size();
                            ekk.A00 = size2;
                            boolean z = ek0 != null ? ek0.A01 : false;
                            ekk.A03 = z;
                            if (ek0 == null || (str = ek0.A00.A02) == null) {
                                str = "";
                            }
                            ekk.A02 = str;
                            FbUserSession fbUserSession = ekk.A05;
                            ekk.A01 = AbstractC22355AkG.A06(fbUserSession);
                            if (!z) {
                                context = ekk.A04;
                                i2 = 2132017904;
                            } else if (size2 > 0) {
                                string = ekk.A04.getString(2132017905, Integer.valueOf(size2));
                                C24750yX.A0F(string);
                                if (ek0 != null && (immutableList = ek0.A00.A00) != null) {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    it = immutableList.iterator();
                                    while (it.hasNext()) {
                                        Entity entity = (Entity) it.next();
                                        C24750yX.A0F(entity);
                                        User user = entity.A02;
                                        List listA1F = AbstractC16250gj.A1F((user == null || (picSquareA04 = user.A04()) == null || (immutableList2 = picSquareA04.mPicSquareUrlsWithSizes) == null || (picSquareUrlWithSize = (PicSquareUrlWithSize) AbstractC12100Xa.A0V(immutableList2)) == null) ? null : picSquareUrlWithSize.url);
                                        GroupPresenceInfo groupPresenceInfo = entity.A01;
                                        if (groupPresenceInfo == null || (list = groupPresenceInfo.A01) == null) {
                                            list = C17700kr.A00;
                                        }
                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                        Iterator it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            PicSquare picSquareA042 = C18N.A0Z(it2).A04();
                                            if (picSquareA042 == null || (list2 = picSquareA042.mPicSquareUrlsWithSizes) == null) {
                                                list2 = C17700kr.A00;
                                            }
                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                            Iterator it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                String str3 = ((PicSquareUrlWithSize) it3.next()).url;
                                                if (str3 != null) {
                                                    arrayListA0t3.add(str3);
                                                }
                                            }
                                            AbstractC11850Vz.A05(arrayListA0t3, arrayListA0t2);
                                        }
                                        AbstractC11850Vz.A05(AbstractC12100Xa.A0e(arrayListA0t2, listA1F), arrayListA0t);
                                    }
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                    for (Object obj : arrayListA0t) {
                                        String str4 = (String) obj;
                                        if (hashSetA0x.add(AbstractC18130li.A0I(str4, "?", str4))) {
                                            arrayListA0t4.add(obj);
                                        }
                                    }
                                    listA0p = AbstractC12100Xa.A0p(arrayListA0t4, 3);
                                    if (listA0p == null) {
                                    }
                                    C109835Da c109835Da = new C109835Da(string, listA0p);
                                    MigColorScheme migColorScheme = ekk.A07;
                                    boolean z2 = ekk.A03;
                                    str2 = ekk.A02;
                                    if (str2 != null) {
                                        C24750yX.A0O("rankingRequestId");
                                    } else {
                                        arrayListA0u.add(new C45911zz(new C22675Apb(fbUserSession, c109835Da, migColorScheme, str2, ekk.A00, ekk.A01, z2), null, null, null, null, null, "Active Now Nav Button", "ActiveNowListButton"));
                                    }
                                }
                                listA0p = C17700kr.A00;
                                C109835Da c109835Da2 = new C109835Da(string, listA0p);
                                MigColorScheme migColorScheme2 = ekk.A07;
                                boolean z22 = ekk.A03;
                                str2 = ekk.A02;
                                if (str2 != null) {
                                }
                            } else {
                                context = ekk.A04;
                                i2 = 2132017906;
                            }
                            string = context.getString(i2);
                            C24750yX.A0F(string);
                            if (ek0 != null) {
                                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                it = immutableList.iterator();
                                while (it.hasNext()) {
                                }
                                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                ArrayList arrayListA0t42 = AnonymousClass001.A0t();
                                while (r10.hasNext()) {
                                }
                                listA0p = AbstractC12100Xa.A0p(arrayListA0t42, 3);
                                if (listA0p == null) {
                                }
                                C109835Da c109835Da22 = new C109835Da(string, listA0p);
                                MigColorScheme migColorScheme22 = ekk.A07;
                                boolean z222 = ekk.A03;
                                str2 = ekk.A02;
                                if (str2 != null) {
                                }
                            }
                            listA0p = C17700kr.A00;
                            C109835Da c109835Da222 = new C109835Da(string, listA0p);
                            MigColorScheme migColorScheme222 = ekk.A07;
                            boolean z2222 = ekk.A03;
                            str2 = ekk.A02;
                            if (str2 != null) {
                            }
                        }
                        while (true) {
                            size = arrayListA0u.size();
                            i = this.A00;
                            if (i == -1) {
                                i = A00() ? 1 : 0;
                                if (A02()) {
                                    i++;
                                }
                                if (A01()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            if (size < i) {
                                return arrayListA0u;
                            }
                            arrayListA0u.add(null);
                        }
                    } else {
                        C2N6.A07(string2, "contentDescription");
                    }
                } else {
                    if (A01()) {
                    }
                    while (true) {
                        size = arrayListA0u.size();
                        i = this.A00;
                        if (i == -1) {
                        }
                        if (size < i) {
                        }
                        arrayListA0u.add(null);
                    }
                }
                throw C0RU.createAndThrow();
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void Bur(View view, String str, String str2, int i) {
        C62112rg c62112rgA0A;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0D;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onClick");
        try {
            try {
                try {
                    if (!str.equals("FacebookButton") || !A00()) {
                        if (str.equals("Montage") && A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.montage.tabtoolbarbutton.atstoolbarbutton.atsbutton.PersistentATSTabButtonImplementation", "onClick");
                            PersistentATSTabButtonImplementation persistentATSTabButtonImplementation = this.A03;
                            C6HZ c6hz = C6HZ.A04;
                            C6HV c6hv = C6HV.A0r;
                            C81463qK c81463qK = (C81463qK) C273418w.A0D(persistentATSTabButtonImplementation.A02);
                            Context context = persistentATSTabButtonImplementation.A00;
                            AbstractC10200Or.A09(context, MontageComposerActivity.A1A(context, AbstractC147896v0.A02(context, c81463qK, c6hz, c6hv), NavigationTrigger.A03("messenger_montage_tab_toolbar_persistent_ats")));
                            c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_tab_toolbar_ats");
                            if (c62112rgA0A.isSampled()) {
                                c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "stories_tab_persistent_ats_click");
                                c62112rgA0A.Beo();
                            }
                        } else if (str.equals("ActiveNowListButton") && A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.highlightstab.activenow.buttons.entrypointstoriestab.ActiveNowButtonStoriesTab", "onClick");
                            EKK ekk = this.A02.A00;
                            InterfaceC883249o interfaceC883249o = ekk.A06;
                            if (interfaceC883249o != null) {
                                interfaceC883249o.CfJ(ekk.A05, ekk.A04);
                            }
                            C27569Cxn c27569Cxn = (C27569Cxn) C272118f.A01(83304);
                            boolean z = ekk.A03;
                            String str3 = ekk.A02;
                            if (str3 == null) {
                                C24750yX.A0O("rankingRequestId");
                                throw C0RU.createAndThrow();
                            }
                            int i2 = ekk.A00;
                            long j = ekk.A01;
                            c62112rgA0A = C18O.A0A(C273418w.A03(c27569Cxn.A00), C18M.A00(1705));
                            if (c62112rgA0A.isSampled()) {
                                ESY esy = new ESY();
                                AbstractC22360AkL.A14(C2KN.A06, esy);
                                EnumC81693qi enumC81693qi = z ? EnumC81693qi.A02 : EnumC81693qi.A03;
                                ESZ esz = new ESZ();
                                esz.A01(enumC81693qi, "type");
                                C30549ESc c30549ESc = new C30549ESc();
                                AbstractC22358AkJ.A16(c30549ESc, j);
                                C30548ESb c30548ESb = new C30548ESb();
                                c30548ESb.A07(TraceFieldType.RequestID, str3);
                                C30547ESa c30547ESa = new C30547ESa();
                                c30547ESa.A01(C2KS.A06, "type");
                                c30547ESa.A02(c30549ESc, "user");
                                c30547ESa.A02(c30548ESb, "ranking");
                                c30547ESa.A06(C18M.A00(519), C18N.A0l(i2));
                                c30547ESa.A02(esz, "button");
                                c62112rgA0A.A0C();
                                C62112rg.A01(esy, c30547ESa, c62112rgA0A);
                                c62112rgA0A.Beo();
                            }
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("growth.messaging.fbentrypoint.toolbarbutton.stories.storiesfbbutton.StoriesFbButtonImplementation", "onClick");
                    StoriesFbButtonImplementation storiesFbButtonImplementation = this.A01;
                    FbUserSession fbUserSession = storiesFbButtonImplementation.A00;
                    C42301tT c42301tT = (C42301tT) AbstractC29061Hl.A06(fbUserSession, 68111);
                    C272118f.A01(68120);
                    C45641zY c45641zY = storiesFbButtonImplementation.A01;
                    C2GJ c2gj = C2GJ.INBOX_STORIES;
                    C24750yX.A0G(c42301tT, 1);
                    C45641zY.A00(c2gj, fbUserSession, c45641zY, c42301tT);
                    C18P.A18(c1ye);
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void CA4(String str) {
        C18N.A19();
        C18Q.A0R(this.A0D);
    }

    @Override // p000X.InterfaceC89354Es
    public boolean CDO(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0D;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onLongClick");
        try {
            if (!str.equals("FacebookButton") || !A00()) {
                c1ye.A00();
                return false;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("growth.messaging.fbentrypoint.toolbarbutton.stories.storiesfbbutton.StoriesFbButtonImplementation", "onLongClick");
            try {
                try {
                    StoriesFbButtonImplementation storiesFbButtonImplementation = this.A01;
                    FbUserSession fbUserSession = storiesFbButtonImplementation.A00;
                    C42301tT c42301tT = (C42301tT) AbstractC29061Hl.A06(fbUserSession, 68111);
                    C272118f.A01(68120);
                    C45641zY c45641zY = storiesFbButtonImplementation.A01;
                    C2GJ c2gj = C2GJ.INBOX_STORIES;
                    C24750yX.A0G(c42301tT, 1);
                    C45641zY.A00(c2gj, fbUserSession, c45641zY, c42301tT);
                    return true;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void CeT(C41681s6 c41681s6, String str, String str2, int i) {
        C18N.A19();
        C18Q.A0Q(this.A0D);
    }
}
