package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8Zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178198Zj {
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Context A09;
    public final C0X0 A0A;
    public final FbUserSession A0B;
    public final C1GB A0D;
    public final InterfaceC21980Add A0F;
    public final C178178Zh A0G;
    public final C6T5 A0H;
    public final InterfaceC21984Adh A0I;
    public final InterfaceC21985Adi A0J;
    public final InterfaceC22115Afx A0K;
    public final InterfaceC22326Ajn A0L;
    public final InterfaceC22325Ajm A0M;
    public final InterfaceC22117Afz A0N;
    public final C181488gO A0O;
    public final EnumC182458iJ A0P;
    public final Capabilities A0Q;
    public final C4H5 A0R;
    public final C4H2 A0C = C1Y9.A02;
    public final C1YE A0E = C1YE.A01;

    public C178198Zj(Context context, C0X0 c0x0, FbUserSession fbUserSession, C1GB c1gb, InterfaceC21980Add interfaceC21980Add, C178178Zh c178178Zh, C6T5 c6t5, InterfaceC21984Adh interfaceC21984Adh, InterfaceC21985Adi interfaceC21985Adi, InterfaceC22115Afx interfaceC22115Afx, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC22325Ajm interfaceC22325Ajm, InterfaceC22117Afz interfaceC22117Afz, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, Capabilities capabilities, C4H5 c4h5) {
        this.A09 = context;
        this.A0P = enumC182458iJ;
        this.A0O = c181488gO;
        this.A0Q = capabilities;
        this.A0A = c0x0;
        this.A0D = c1gb;
        this.A0H = c6t5;
        this.A0R = c4h5;
        this.A0L = interfaceC22326Ajn;
        this.A0M = interfaceC22325Ajm;
        this.A0G = c178178Zh;
        this.A0F = interfaceC21980Add;
        this.A0N = interfaceC22117Afz;
        this.A0I = interfaceC21984Adh;
        this.A0J = interfaceC21985Adi;
        this.A0K = interfaceC22115Afx;
        this.A0B = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #2 {Exception -> 0x006a, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x005e, B:26:0x0060, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:30:0x0066, B:31:0x0069), top: B:45:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C178198Zj c178198Zj) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178198Zj.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.audio.threadview.messageattachment.AudioMessageAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.audio.plugins.threadview.AudioThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178228Zm.A00;
                        if (i2 != i || (bool = AbstractC178228Zm.A01) == null) {
                            if (AbstractC178228Zm.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.audio.threadview.AudioThreadviewKillSwitch");
                                try {
                                    try {
                                        AbstractC178228Zm.A01 = true;
                                        AbstractC178228Zm.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178228Zm.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C24750yX.A0G(enumC182458iJ, 0);
                        Object obj = enumC182458iJ == EnumC182458iJ.A0Q ? C1Y5.A02 : C1Y5.A03;
                        c178198Zj.A02 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178198Zj.A02 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A02 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x0045, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C178198Zj c178198Zj) {
        boolean zA00;
        Boolean bool;
        if (c178198Zj.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.media.ephemeralmedia.core.threadview.messageattachment.FallbackEphemeralMessageAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.media.ephemeralmedia.plugins.core.EphemeralMediaCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180878f6.A00 != i || (bool = AbstractC180878f6.A01) == null) ? AbstractC180878f6.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C24750yX.A0G(enumC182458iJ, 0);
                        Object obj = enumC182458iJ == EnumC182458iJ.A0m ? C1Y5.A02 : C1Y5.A03;
                        c178198Zj.A03 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178198Zj.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A03 != C1Y5.A03;
    }

    public static boolean A02(C178198Zj c178198Zj) {
        boolean zA00;
        Boolean bool;
        List list;
        if (c178198Zj.A04 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.media.threadview.dolphinphotomessageattachment.DolphinPhotoMessageAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.media.plugins.threadview.MediaThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178218Zl.A00 != i || (bool = AbstractC178218Zl.A01) == null) ? AbstractC178218Zl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178198Zj.A0O;
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(enumC182458iJ, 2);
                        if (enumC182458iJ == EnumC182458iJ.A0O && (list = c181488gO.A0R) != null && !list.isEmpty()) {
                            list.get(0);
                        }
                    }
                    c178198Zj.A04 = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178198Zj.A04 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0058, B:21:0x0064, B:22:0x0066, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:36:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C178198Zj c178198Zj) {
        boolean zA00;
        Boolean bool;
        if (c178198Zj.A05 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.media.threadview.informtreatmentphotomessageattachment.InformtreatmentPhotoMessageAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.media.plugins.threadview.MediaThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178218Zl.A00 != i || (bool = AbstractC178218Zl.A01) == null) ? AbstractC178218Zl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C181488gO c181488gO = c178198Zj.A0O;
                        FbUserSession fbUserSession = c178198Zj.A0B;
                        C24750yX.A0G(enumC182458iJ, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        Integer num = C1C7.A00;
                        Object obj = (enumC182458iJ == EnumC182458iJ.A0O && ((C178388a4) new C29931Lm(fbUserSession, 68317).get()).A03(c181488gO)) ? C1Y5.A02 : C1Y5.A03;
                        c178198Zj.A05 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178198Zj.A05 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A05 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x0045, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C178198Zj c178198Zj) {
        boolean zA00;
        Boolean bool;
        if (c178198Zj.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.media.threadview.messageattachment.PhotoMessageAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.media.plugins.threadview.MediaThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178218Zl.A00 != i || (bool = AbstractC178218Zl.A01) == null) ? AbstractC178218Zl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C24750yX.A0G(enumC182458iJ, 0);
                        Object obj = enumC182458iJ == EnumC182458iJ.A0O ? C1Y5.A02 : C1Y5.A03;
                        c178198Zj.A06 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178198Zj.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x0045, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C178198Zj c178198Zj) {
        boolean zA00;
        Boolean bool;
        if (c178198Zj.A07 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.stickers.core.messageattachment.StickerMessageAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.stickers.plugins.core.StickersCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178208Zk.A00 != i || (bool = AbstractC178208Zk.A01) == null) ? AbstractC178208Zk.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C24750yX.A0G(enumC182458iJ, 0);
                        Object obj = enumC182458iJ == EnumC182458iJ.A0V ? C1Y5.A02 : C1Y5.A03;
                        c178198Zj.A07 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178198Zj.A07 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A07 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0058, B:21:0x0064, B:22:0x0066, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:36:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C178198Zj c178198Zj) {
        boolean zA00;
        Boolean bool;
        if (c178198Zj.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178198Zj.A0E;
            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadview.messageattachment.MessageRequestPhotoAttachment");
            try {
                try {
                    Boolean boolBZU = c178198Zj.A0C.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.WellbeingUnknowncontactMessagerequestsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182608ic.A00 != i || (bool = AbstractC182608ic.A01) == null) ? AbstractC182608ic.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EnumC182458iJ enumC182458iJ = c178198Zj.A0P;
                        C181488gO c181488gO = c178198Zj.A0O;
                        FbUserSession fbUserSession = c178198Zj.A0B;
                        C24750yX.A0G(enumC182458iJ, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        Integer num = C1C7.A00;
                        Object obj = (enumC182458iJ == EnumC182458iJ.A0O && ((C178388a4) new C29931Lm(fbUserSession, 68317).get()).A02(c181488gO)) ? C1Y5.A02 : C1Y5.A03;
                        c178198Zj.A08 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178198Zj.A08 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178198Zj.A08 != C1Y5.A03;
    }
}
