package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHy */
/* loaded from: classes6.dex */
public final class C28001DHy implements InterfaceC30158EAs {
    public Context A00;
    public View A01;
    public C0X0 A02;
    public AbstractC89334Eq A03;
    public FbUserSession A04;
    public C4H2 A05;
    public C41681s6 A06;
    public ThreadKey A07;
    public C1YE A08;
    public C27465CvZ A09;
    public CZT A0A;
    public User A0B;
    public List A0C;
    public AdvancedCryptoSharedFilesTabContentImplementation A0D;
    public AdvancedCryptoSharedLinksTabContentImplementation A0E;
    public AdvancedCryptoSharedMediaTabContentImplementation A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;

    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8 A[Catch: Exception -> 0x00e4, all -> 0x00ea, TryCatch #2 {Exception -> 0x00e4, blocks: (B:54:0x0012, B:56:0x0016, B:58:0x001c, B:72:0x0051, B:74:0x005f, B:76:0x00da, B:75:0x00d8, B:59:0x0021, B:61:0x0027, B:63:0x002b, B:64:0x0030, B:70:0x0049, B:67:0x0036, B:69:0x0046, B:80:0x00e0, B:81:0x00e3), top: B:95:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.sharedcontent.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.SharedcontentAdvancedcryptofilesKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQZ.A00;
                        if (i2 != i || (bool = CQZ.A01) == null) {
                            if (CQZ.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.sharedcontent.advancedcryptofiles.SharedcontentAdvancedcryptofilesKillSwitch");
                                try {
                                    try {
                                        CQZ.A01 = true;
                                        CQZ.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = CQZ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        List list = this.A0C;
                        C24750yX.A0G(list, 0);
                        if (list.contains(AdvancedCryptoSharedFilesTabContentImplementation.A0G)) {
                            C41681s6 c41681s6 = this.A06;
                            ThreadKey threadKey = this.A07;
                            User user = this.A0B;
                            C27465CvZ c27465CvZ = this.A09;
                            AbstractC89334Eq abstractC89334Eq = this.A03;
                            C0X0 c0x0 = this.A02;
                            CZT czt = this.A0A;
                            FbUserSession fbUserSession = this.A04;
                            C24750yX.A0G(c41681s6, 1);
                            AbstractC22363AkO.A0u(2, threadKey, c27465CvZ, abstractC89334Eq, c0x0);
                            AbstractC22360AkL.A1Q(czt, fbUserSession);
                            AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = new AdvancedCryptoSharedFilesTabContentImplementation();
                            advancedCryptoSharedFilesTabContentImplementation.A07 = c41681s6;
                            advancedCryptoSharedFilesTabContentImplementation.A0A = threadKey;
                            advancedCryptoSharedFilesTabContentImplementation.A0E = user;
                            advancedCryptoSharedFilesTabContentImplementation.A0B = c27465CvZ;
                            advancedCryptoSharedFilesTabContentImplementation.A01 = abstractC89334Eq;
                            advancedCryptoSharedFilesTabContentImplementation.A00 = c0x0;
                            advancedCryptoSharedFilesTabContentImplementation.A0C = czt;
                            advancedCryptoSharedFilesTabContentImplementation.A02 = fbUserSession;
                            advancedCryptoSharedFilesTabContentImplementation.A06 = C273518x.A00(68528);
                            advancedCryptoSharedFilesTabContentImplementation.A03 = C273318u.A00(98420);
                            advancedCryptoSharedFilesTabContentImplementation.A08 = new C52082Sn();
                            advancedCryptoSharedFilesTabContentImplementation.A04 = C273318u.A00(69122);
                            advancedCryptoSharedFilesTabContentImplementation.A0D = new C27004CnG(advancedCryptoSharedFilesTabContentImplementation);
                            advancedCryptoSharedFilesTabContentImplementation.A05 = C273318u.A00(83173);
                            AbstractC272018e.A05(83169);
                            advancedCryptoSharedFilesTabContentImplementation.A09 = D0L.A00(C41681s6.A00(c41681s6), fbUserSession, threadKey);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0D = advancedCryptoSharedFilesTabContentImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e2) {
                    this.A0G = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00de A[Catch: Exception -> 0x00ea, all -> 0x00f0, TryCatch #2 {Exception -> 0x00ea, blocks: (B:53:0x0012, B:55:0x0016, B:57:0x001c, B:71:0x0051, B:73:0x005f, B:75:0x00e0, B:74:0x00de, B:58:0x0021, B:60:0x0027, B:62:0x002b, B:63:0x0030, B:69:0x0049, B:66:0x0036, B:68:0x0046, B:79:0x00e6, B:80:0x00e9), top: B:92:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.sharedcontent.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.SharedcontentAdvancedcryptolinksKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC26057CQa.A00;
                        if (i2 != i || (bool = AbstractC26057CQa.A01) == null) {
                            if (AbstractC26057CQa.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.sharedcontent.advancedcryptolinks.SharedcontentAdvancedcryptolinksKillSwitch");
                                try {
                                    try {
                                        AbstractC26057CQa.A01 = true;
                                        AbstractC26057CQa.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC26057CQa.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        List list = this.A0C;
                        C24750yX.A0G(list, 0);
                        if (list.contains(AdvancedCryptoSharedLinksTabContentImplementation.A0L)) {
                            C41681s6 c41681s6 = this.A06;
                            ThreadKey threadKey = this.A07;
                            User user = this.A0B;
                            C27465CvZ c27465CvZ = this.A09;
                            AbstractC89334Eq abstractC89334Eq = this.A03;
                            CZT czt = this.A0A;
                            FbUserSession fbUserSession = this.A04;
                            C24750yX.A0G(c41681s6, 1);
                            AbstractC22363AkO.A0u(2, threadKey, c27465CvZ, abstractC89334Eq, czt);
                            C24750yX.A0G(fbUserSession, 7);
                            AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = new AdvancedCryptoSharedLinksTabContentImplementation();
                            advancedCryptoSharedLinksTabContentImplementation.A07 = c41681s6;
                            advancedCryptoSharedLinksTabContentImplementation.A0A = threadKey;
                            advancedCryptoSharedLinksTabContentImplementation.A0E = user;
                            advancedCryptoSharedLinksTabContentImplementation.A0B = c27465CvZ;
                            advancedCryptoSharedLinksTabContentImplementation.A00 = abstractC89334Eq;
                            advancedCryptoSharedLinksTabContentImplementation.A0C = czt;
                            advancedCryptoSharedLinksTabContentImplementation.A01 = fbUserSession;
                            advancedCryptoSharedLinksTabContentImplementation.A0D = new DQN(advancedCryptoSharedLinksTabContentImplementation);
                            advancedCryptoSharedLinksTabContentImplementation.A08 = new C52082Sn();
                            advancedCryptoSharedLinksTabContentImplementation.A02 = C273318u.A00(98420);
                            advancedCryptoSharedLinksTabContentImplementation.A05 = C273318u.A00(81978);
                            advancedCryptoSharedLinksTabContentImplementation.A06 = C273518x.A00(68528);
                            advancedCryptoSharedLinksTabContentImplementation.A04 = C273318u.A00(69122);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            advancedCryptoSharedLinksTabContentImplementation.A03 = C27791Ba.A00(contextA00, 68367);
                            AbstractC272018e.A05(83169);
                            advancedCryptoSharedLinksTabContentImplementation.A09 = D0L.A00(contextA00, fbUserSession, threadKey);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0E = advancedCryptoSharedLinksTabContentImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e2) {
                    this.A0H = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.SharedcontentAdvancedcryptomediaKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC26058CQb.A00;
                        if (i2 != i || (bool = AbstractC26058CQb.A01) == null) {
                            if (AbstractC26058CQb.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.sharedcontent.advancedcryptomedia.SharedcontentAdvancedcryptomediaKillSwitch");
                                try {
                                    try {
                                        AbstractC26058CQb.A01 = true;
                                        AbstractC26058CQb.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC26058CQb.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        C41681s6 c41681s6 = this.A06;
                        ThreadKey threadKey = this.A07;
                        User user = this.A0B;
                        C27465CvZ c27465CvZ = this.A09;
                        AbstractC89334Eq abstractC89334Eq = this.A03;
                        C0X0 c0x0 = this.A02;
                        CZT czt = this.A0A;
                        View view = this.A01;
                        FbUserSession fbUserSession = this.A04;
                        C24750yX.A0G(c41681s6, 1);
                        AbstractC22363AkO.A0u(2, threadKey, c27465CvZ, abstractC89334Eq, c0x0);
                        C18O.A1Q(czt, 7, fbUserSession);
                        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = new AdvancedCryptoSharedMediaTabContentImplementation();
                        advancedCryptoSharedMediaTabContentImplementation.A0A = c41681s6;
                        advancedCryptoSharedMediaTabContentImplementation.A0D = threadKey;
                        advancedCryptoSharedMediaTabContentImplementation.A0L = user;
                        advancedCryptoSharedMediaTabContentImplementation.A0G = c27465CvZ;
                        advancedCryptoSharedMediaTabContentImplementation.A02 = abstractC89334Eq;
                        advancedCryptoSharedMediaTabContentImplementation.A01 = c0x0;
                        advancedCryptoSharedMediaTabContentImplementation.A0I = czt;
                        advancedCryptoSharedMediaTabContentImplementation.A00 = view;
                        advancedCryptoSharedMediaTabContentImplementation.A03 = fbUserSession;
                        advancedCryptoSharedMediaTabContentImplementation.A09 = C273518x.A00(68528);
                        advancedCryptoSharedMediaTabContentImplementation.A04 = C273518x.A00(131089);
                        advancedCryptoSharedMediaTabContentImplementation.A06 = C273318u.A00(98420);
                        advancedCryptoSharedMediaTabContentImplementation.A07 = C273318u.A00(83174);
                        advancedCryptoSharedMediaTabContentImplementation.A0R = AnonymousClass001.A0x();
                        advancedCryptoSharedMediaTabContentImplementation.A0S = C18170lm.A00;
                        Integer num = C0RG.A0C;
                        advancedCryptoSharedMediaTabContentImplementation.A0V = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 31);
                        advancedCryptoSharedMediaTabContentImplementation.A0X = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 33);
                        advancedCryptoSharedMediaTabContentImplementation.A0W = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 32);
                        advancedCryptoSharedMediaTabContentImplementation.A0U = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 30);
                        advancedCryptoSharedMediaTabContentImplementation.A0T = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 29);
                        advancedCryptoSharedMediaTabContentImplementation.A0Y = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 34);
                        advancedCryptoSharedMediaTabContentImplementation.A0Z = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 35);
                        advancedCryptoSharedMediaTabContentImplementation.A0a = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 36);
                        advancedCryptoSharedMediaTabContentImplementation.A0b = C22605AoO.A00(num, advancedCryptoSharedMediaTabContentImplementation, 39);
                        advancedCryptoSharedMediaTabContentImplementation.A0H = (C26513Cem) C272118f.A01(83103);
                        advancedCryptoSharedMediaTabContentImplementation.A0k = C18N.A1X(C1CO.A03(), 72342998910051736L);
                        advancedCryptoSharedMediaTabContentImplementation.A0c = C18N.A1X(C1CO.A03(), 72342998910117273L);
                        advancedCryptoSharedMediaTabContentImplementation.A0d = C18N.A1X(C1CO.A03(), 72342998910182810L);
                        advancedCryptoSharedMediaTabContentImplementation.A0J = new C27005CnH(advancedCryptoSharedMediaTabContentImplementation);
                        advancedCryptoSharedMediaTabContentImplementation.A0E = new DQL(advancedCryptoSharedMediaTabContentImplementation);
                        advancedCryptoSharedMediaTabContentImplementation.A08 = C273318u.A00(164118);
                        advancedCryptoSharedMediaTabContentImplementation.A0B = new C52082Sn();
                        advancedCryptoSharedMediaTabContentImplementation.A05 = C273318u.A00(147486);
                        AbstractC272018e.A05(83169);
                        Context contextA00 = C41681s6.A00(c41681s6);
                        advancedCryptoSharedMediaTabContentImplementation.A0C = D0L.A00(contextA00, fbUserSession, threadKey);
                        C273418w.A0G(advancedCryptoSharedMediaTabContentImplementation.A08);
                        Cy5 cy5 = new Cy5(contextA00, threadKey);
                        advancedCryptoSharedMediaTabContentImplementation.A0F = cy5;
                        cy5.A01();
                        advancedCryptoSharedMediaTabContentImplementation.A0K = new C27006CnI(advancedCryptoSharedMediaTabContentImplementation);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0F = advancedCryptoSharedMediaTabContentImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0I = obj;
                } catch (Exception e2) {
                    this.A0I = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00b7 A[Catch: Exception -> 0x0459, all -> 0x045b, TryCatch #2 {all -> 0x045b, blocks: (B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:314:0x001b, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x016a A[Catch: Exception -> 0x0459, all -> 0x045b, TryCatch #2 {all -> 0x045b, blocks: (B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:314:0x001b, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0211 A[Catch: Exception -> 0x0459, all -> 0x045b, TryCatch #2 {all -> 0x045b, blocks: (B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:314:0x001b, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0267 A[Catch: Exception -> 0x0459, all -> 0x045b, TryCatch #2 {all -> 0x045b, blocks: (B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:314:0x001b, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0279 A[Catch: Exception -> 0x0459, all -> 0x045b, TryCatch #2 {all -> 0x045b, blocks: (B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:314:0x001b, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0318 A[Catch: Exception -> 0x0459, all -> 0x045b, TryCatch #2 {all -> 0x045b, blocks: (B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:314:0x001b, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x044f A[Catch: all -> 0x0464, PHI: r2 r4
      0x044f: PHI (r2v112 long) = (r2v19 long), (r2v49 long), (r2v116 long) binds: [B:297:0x0446, B:299:0x044d, B:174:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x044f: PHI (r4v20 X.1GB) = (r4v4 X.1GB), (r4v10 X.1GB), (r4v22 X.1GB) binds: [B:297:0x0446, B:299:0x044d, B:174:0x0080] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0464, blocks: (B:163:0x0011, B:165:0x001d, B:167:0x0023, B:172:0x0078, B:300:0x044f, B:306:0x045c, B:307:0x045f, B:175:0x0082, B:177:0x008a, B:179:0x0090, B:298:0x0447, B:266:0x02e7, B:268:0x02ef, B:270:0x02f5, B:295:0x043e, B:168:0x002b, B:170:0x0031, B:171:0x0074, B:304:0x045a, B:180:0x0098, B:182:0x00a5, B:184:0x00ad, B:186:0x00b3, B:189:0x00d8, B:191:0x00f5, B:193:0x00fc, B:196:0x012b, B:197:0x012f, B:203:0x014d, B:200:0x0145, B:204:0x015d, B:206:0x0163, B:207:0x0167, B:209:0x016f, B:211:0x017c, B:210:0x0176, B:214:0x0185, B:230:0x01d0, B:215:0x018c, B:217:0x0195, B:220:0x019e, B:226:0x01c1, B:221:0x01a5, B:222:0x01ac, B:225:0x01bb, B:229:0x01ca, B:233:0x01da, B:236:0x01ea, B:208:0x016a, B:239:0x01f6, B:240:0x01fa, B:242:0x0202, B:244:0x0206, B:251:0x024d, B:253:0x0267, B:254:0x026f, B:256:0x0279, B:246:0x0211, B:247:0x0219, B:249:0x021f, B:188:0x00b7, B:259:0x02a4, B:261:0x02a8, B:262:0x02ac, B:264:0x02ba, B:265:0x02bc, B:271:0x02fd, B:273:0x030a, B:275:0x0312, B:286:0x037d, B:288:0x03c4, B:289:0x03c6, B:291:0x03d3, B:292:0x03ff, B:294:0x040a, B:277:0x0318, B:279:0x033a, B:281:0x033e, B:282:0x0342, B:284:0x0350, B:285:0x0352), top: B:313:0x0011, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.google.common.collect.ImmutableList$Builder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0kr] */
    @Override // p000X.InterfaceC30158EAs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ALK(MigColorScheme migColorScheme, String str) {
        C1GB c1gbA2N;
        ThreadSummary threadSummary;
        long j;
        SK6 sk6;
        ?? A0t;
        ThreadSummary threadSummary2;
        SK6 sk62;
        ImmutableList immutableListA01;
        ThreadSummary threadSummary3;
        String strA00;
        String strA002;
        String strA003;
        String strA004;
        String strA005;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "createPageContent");
        ThreadCustomization threadCustomizationBIp = null;
        try {
            try {
                try {
                    if (str.equals("ARMADILLO_MEDIA") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation", "createPageContent");
                        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A0F;
                        if (advancedCryptoSharedMediaTabContentImplementation.A0k) {
                            C29975E3q c29975E3qA01 = C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 7);
                            C22371AkX c22371AkX = new C22371AkX(7, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 8), advancedCryptoSharedMediaTabContentImplementation);
                            Set set = advancedCryptoSharedMediaTabContentImplementation.A0R;
                            Set set2 = advancedCryptoSharedMediaTabContentImplementation.A0S;
                            boolean z = advancedCryptoSharedMediaTabContentImplementation.A0d;
                            boolean z2 = advancedCryptoSharedMediaTabContentImplementation.A0c;
                            long j2 = C25063Bps.A0A;
                            C18O.A1M(set, 2, set2);
                            C25063Bps c25063Bps = new C25063Bps();
                            c25063Bps.A00 = migColorScheme;
                            c25063Bps.A01 = set;
                            c25063Bps.A04 = c29975E3qA01;
                            c25063Bps.A02 = set2;
                            c25063Bps.A03 = c22371AkX;
                            c25063Bps.A06 = z;
                            c25063Bps.A05 = z2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1gbA2N = AbstractC165607oQ.A0X(AbstractC165607oQ.A0V(c25063Bps, advancedCryptoSharedMediaTabContentImplementation.A0A), AdvancedCryptoSharedMediaTabContentImplementation.A00(advancedCryptoSharedMediaTabContentImplementation, migColorScheme));
                        } else {
                            c1gbA2N = AdvancedCryptoSharedMediaTabContentImplementation.A00(advancedCryptoSharedMediaTabContentImplementation, migColorScheme);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ARMADILLO_LINKS") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation", "createPageContent");
                        AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = this.A0E;
                        MutableLiveData mutableLiveData = advancedCryptoSharedLinksTabContentImplementation.A09.A07;
                        if (mutableLiveData.mObservers.A00 <= 0 || !((sk62 = (SK6) mutableLiveData.getValue()) == null || C18N.A04(sk62) != 0 || advancedCryptoSharedLinksTabContentImplementation.A0K)) {
                            C41681s6 c41681s6 = advancedCryptoSharedLinksTabContentImplementation.A07;
                            BZU bzuA05 = C25388Bvo.A05(c41681s6);
                            bzuA05.A2Q(advancedCryptoSharedLinksTabContentImplementation.A01);
                            bzuA05.A2P(2132029153);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            User user = advancedCryptoSharedLinksTabContentImplementation.A0E;
                            ThreadKey threadKey = advancedCryptoSharedLinksTabContentImplementation.A0A;
                            C27859DAp c27859DAp = advancedCryptoSharedLinksTabContentImplementation.A09;
                            ThreadSummaryDataModel threadSummaryDataModelA00 = C27859DAp.A00(c27859DAp);
                            if (threadSummaryDataModelA00 != null && (threadSummary2 = threadSummaryDataModelA00.A00) != null) {
                                threadCustomizationBIp = threadSummary2.BIp();
                            }
                            C37991kY c37991kY = (C37991kY) C273418w.A0D(advancedCryptoSharedLinksTabContentImplementation.A02);
                            ThreadSummaryDataModel threadSummaryDataModelA002 = C27859DAp.A00(c27859DAp);
                            bzuA05.A2S(AbstractC26512Cel.A00(contextA00, c37991kY, threadKey, threadCustomizationBIp, threadSummaryDataModelA002 != null ? threadSummaryDataModelA002.A00 : null, user, 2132029154, 2132029157, 2132029156, 2132029155));
                            bzuA05.A2R(migColorScheme);
                            c1gbA2N = bzuA05.A2N();
                            C24750yX.A0C(c1gbA2N);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            SK6 sk63 = (SK6) mutableLiveData.getValue();
                            FbUserSession fbUserSession = advancedCryptoSharedLinksTabContentImplementation.A01;
                            C123075qq c123075qq = (C123075qq) C273418w.A0D(advancedCryptoSharedLinksTabContentImplementation.A06);
                            C18O.A1K(fbUserSession, 0, c123075qq);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (sk63 != null) {
                                int iA04 = C18N.A04(sk63);
                                for (int i = 0; i < iA04; i++) {
                                    long j3 = sk63.mResultSet.getLong(i, 7);
                                    Uri uriA00 = A4c.A00(c123075qq, null, sk63.mResultSet.getString(i, 73));
                                    String string = sk63.mResultSet.getString(i, 53);
                                    Uri uriA002 = A4c.A00(c123075qq, C0RG.A01, sk63.mResultSet.getString(i, 25));
                                    if (uriA00 != null) {
                                        if (string == null) {
                                            string = C24750yX.A03(uriA00);
                                        }
                                        String strA03 = C24750yX.A03(uriA00);
                                        String strA032 = C24750yX.A03(uriA00);
                                        Uri uriA01 = C0C4.A01(new AnonymousClass154(), strA03);
                                        if (uriA01 == null) {
                                            strA00 = null;
                                        } else if (AbstractC30258EFl.A00(uriA01)) {
                                            strA00 = "Facebook";
                                        } else {
                                            String host = uriA01.getHost();
                                            if (host != null) {
                                                switch (host.hashCode()) {
                                                    case -1830313082:
                                                        if (host.equals("twitter.com")) {
                                                            strA00 = "Twitter";
                                                            break;
                                                        } else {
                                                            strA00 = C2wL.A00(strA03, strA032);
                                                            break;
                                                        }
                                                    case -1638056658:
                                                        if (host.equals(AbstractC93724aA.A00(1716))) {
                                                            strA00 = "Instagram";
                                                            break;
                                                        }
                                                        break;
                                                    case -1631247703:
                                                        strA002 = AbstractC93724aA.A00(1463);
                                                        if (!host.equals(strA002)) {
                                                            strA00 = "Spotify";
                                                            break;
                                                        }
                                                        break;
                                                    case -679381487:
                                                        strA003 = AbstractC93724aA.A00(218);
                                                        if (host.equals(strA003)) {
                                                            strA00 = "YouTube";
                                                            break;
                                                        }
                                                        break;
                                                    case -640005308:
                                                        if (host.equals(AbstractC93724aA.A00(1718))) {
                                                            strA00 = "TikTok";
                                                            break;
                                                        }
                                                        break;
                                                    case -78033866:
                                                        strA003 = AbstractC93724aA.A00(219);
                                                        if (host.equals(strA003)) {
                                                        }
                                                        break;
                                                    case -12310945:
                                                        strA003 = AbstractC93724aA.A00(498);
                                                        if (host.equals(strA003)) {
                                                        }
                                                        break;
                                                    case 3294905:
                                                        strA004 = "m.me";
                                                        if (!host.equals(strA004)) {
                                                            strA00 = "Messenger";
                                                            break;
                                                        }
                                                        break;
                                                    case 139483151:
                                                        strA004 = AbstractC93724aA.A00(497);
                                                        if (!host.equals(strA004)) {
                                                        }
                                                        break;
                                                    case 872556206:
                                                        strA002 = AbstractC93724aA.A00(1607);
                                                        if (!host.equals(strA002)) {
                                                        }
                                                        break;
                                                    case 2013133797:
                                                        strA005 = AbstractC93724aA.A00(213);
                                                        if (!host.equals(strA005)) {
                                                            strA00 = "Threads";
                                                            break;
                                                        }
                                                        break;
                                                    case 2013144065:
                                                        strA005 = AbstractC93724aA.A00(214);
                                                        if (!host.equals(strA005)) {
                                                        }
                                                        break;
                                                }
                                            }
                                        }
                                        arrayListA0t.add(new C23948BRz(uriA00, uriA002, (Boolean) false, string, strA00, j3));
                                    }
                                }
                            }
                            ThreadSummaryDataModel threadSummaryDataModelA003 = C27859DAp.A00(advancedCryptoSharedLinksTabContentImplementation.A09);
                            if (threadSummaryDataModelA003 == null || (threadSummary3 = threadSummaryDataModelA003.A00) == null) {
                                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                                Iterator it = arrayListA0t.iterator();
                                while (it.hasNext()) {
                                    C23948BRz c23948BRz = (C23948BRz) it.next();
                                    arrayListA1R.add(new C23948BRz((Uri) c23948BRz.A03, (Uri) c23948BRz.A02, (Boolean) false, c23948BRz.A05, c23948BRz.A04, c23948BRz.A00));
                                }
                                arrayListA0t = arrayListA1R;
                                C27417Cuh c27417Cuh = (C27417Cuh) C273418w.A0D(advancedCryptoSharedLinksTabContentImplementation.A05);
                                AbstractC165607oQ.A1O(advancedCryptoSharedLinksTabContentImplementation.A07);
                                builder.addAll(c27417Cuh.A00(advancedCryptoSharedLinksTabContentImplementation.A0D, migColorScheme, arrayListA0t));
                                if (advancedCryptoSharedLinksTabContentImplementation.A0K) {
                                    builder.add((Object) new C109195Ao(migColorScheme));
                                }
                                immutableListA01 = C1C4.A01(builder);
                                if (immutableListA01.isEmpty()) {
                                    C31881Euy c31881EuyA05 = C32014Exa.A05(advancedCryptoSharedLinksTabContentImplementation.A07);
                                    c31881EuyA05.A2R(advancedCryptoSharedLinksTabContentImplementation.A01);
                                    AbstractC22363AkO.A1N(c31881EuyA05, immutableListA01);
                                    AbstractC22355AkG.A1H(c31881EuyA05, C29975E3q.A01(advancedCryptoSharedLinksTabContentImplementation, 0));
                                    AbstractC89334Eq abstractC89334Eq = advancedCryptoSharedLinksTabContentImplementation.A00;
                                    C32014Exa c32014Exa = c31881EuyA05.A01;
                                    c32014Exa.A02 = abstractC89334Eq;
                                    c32014Exa.A04 = advancedCryptoSharedLinksTabContentImplementation.A08;
                                    c1gbA2N = c31881EuyA05.A2N();
                                    C24750yX.A0C(c1gbA2N);
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            } else {
                                C273418w.A0G(advancedCryptoSharedLinksTabContentImplementation.A03);
                                if (!C182088hX.A00(threadSummary3)) {
                                }
                                C27417Cuh c27417Cuh2 = (C27417Cuh) C273418w.A0D(advancedCryptoSharedLinksTabContentImplementation.A05);
                                AbstractC165607oQ.A1O(advancedCryptoSharedLinksTabContentImplementation.A07);
                                builder.addAll(c27417Cuh2.A00(advancedCryptoSharedLinksTabContentImplementation.A0D, migColorScheme, arrayListA0t));
                                if (advancedCryptoSharedLinksTabContentImplementation.A0K) {
                                }
                                immutableListA01 = C1C4.A01(builder);
                                if (immutableListA01.isEmpty()) {
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    } else {
                        if (!str.equals("ARMADILLO_FILES") || !A00()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation", "createPageContent");
                        AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = this.A0D;
                        MutableLiveData mutableLiveData2 = advancedCryptoSharedFilesTabContentImplementation.A09.A06;
                        if (mutableLiveData2.mObservers.A00 <= 0 || ((sk6 = (SK6) mutableLiveData2.getValue()) != null && C18N.A04(sk6) == 0)) {
                            C41681s6 c41681s62 = advancedCryptoSharedFilesTabContentImplementation.A07;
                            BZU bzuA052 = C25388Bvo.A05(c41681s62);
                            bzuA052.A2Q(advancedCryptoSharedFilesTabContentImplementation.A02);
                            bzuA052.A2P(2132029148);
                            Context contextA002 = C41681s6.A00(c41681s62);
                            User user2 = advancedCryptoSharedFilesTabContentImplementation.A0E;
                            ThreadKey threadKey2 = advancedCryptoSharedFilesTabContentImplementation.A0A;
                            C27859DAp c27859DAp2 = advancedCryptoSharedFilesTabContentImplementation.A09;
                            ThreadSummaryDataModel threadSummaryDataModelA004 = C27859DAp.A00(c27859DAp2);
                            if (threadSummaryDataModelA004 != null && (threadSummary = threadSummaryDataModelA004.A00) != null) {
                                threadCustomizationBIp = threadSummary.BIp();
                            }
                            C37991kY c37991kY2 = (C37991kY) C273418w.A0D(advancedCryptoSharedFilesTabContentImplementation.A03);
                            ThreadSummaryDataModel threadSummaryDataModelA005 = C27859DAp.A00(c27859DAp2);
                            bzuA052.A2S(AbstractC26512Cel.A00(contextA002, c37991kY2, threadKey2, threadCustomizationBIp, threadSummaryDataModelA005 != null ? threadSummaryDataModelA005.A00 : null, user2, 2132029149, 2132029152, 2132029151, 2132029150));
                            bzuA052.A2R(migColorScheme);
                            c1gbA2N = bzuA052.A2N();
                            C24750yX.A0C(c1gbA2N);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            ?? Builder = ImmutableList.builder();
                            SK6 sk64 = (SK6) mutableLiveData2.getValue();
                            A4c a4c = AbstractC26654ChO.A00;
                            FbUserSession fbUserSession2 = advancedCryptoSharedFilesTabContentImplementation.A02;
                            ArrayList arrayListA02 = a4c.A02(fbUserSession2, advancedCryptoSharedFilesTabContentImplementation.A0A, advancedCryptoSharedFilesTabContentImplementation.A09.A0F, sk64, (C123075qq) C273418w.A0D(advancedCryptoSharedFilesTabContentImplementation.A06), advancedCryptoSharedFilesTabContentImplementation.A0F);
                            C26511Cek c26511Cek = (C26511Cek) C273418w.A0D(advancedCryptoSharedFilesTabContentImplementation.A05);
                            Context contextA003 = C41681s6.A00(advancedCryptoSharedFilesTabContentImplementation.A07);
                            C27004CnG c27004CnG = advancedCryptoSharedFilesTabContentImplementation.A0D;
                            C18O.A1M(fbUserSession2, 0, c27004CnG);
                            if (arrayListA02.isEmpty()) {
                                A0t = C17700kr.A00;
                            } else {
                                A0t = AnonymousClass001.A0t();
                                int size = arrayListA02.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) arrayListA02.get(i2);
                                    C27313CsT c27313CsT = new C27313CsT(contextA003, fbUserSession2, c26511Cek, c27004CnG, migColorScheme);
                                    C24750yX.A0G(interfaceC164647mX, 2);
                                    C109095Ae c109095Ae = new C109095Ae();
                                    c109095Ae.A00 = 481901797 + i2;
                                    c109095Ae.A03 = interfaceC164647mX;
                                    c109095Ae.A02 = migColorScheme;
                                    c109095Ae.A01 = c27313CsT;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    A0t.add(c109095Ae);
                                }
                            }
                            Builder.addAll(A0t);
                            ImmutableList immutableListA012 = C1C4.A01(Builder);
                            if (!immutableListA012.isEmpty()) {
                                C31881Euy c31881EuyA052 = C32014Exa.A05(advancedCryptoSharedFilesTabContentImplementation.A07);
                                c31881EuyA052.A2R(advancedCryptoSharedFilesTabContentImplementation.A02);
                                AbstractC22363AkO.A1N(c31881EuyA052, immutableListA012);
                                AbstractC22355AkG.A1H(c31881EuyA052, C22540AnK.A01(advancedCryptoSharedFilesTabContentImplementation, 47));
                                AbstractC89334Eq abstractC89334Eq2 = advancedCryptoSharedFilesTabContentImplementation.A01;
                                C32014Exa c32014Exa2 = c31881EuyA052.A01;
                                c32014Exa2.A02 = abstractC89334Eq2;
                                c32014Exa2.A04 = advancedCryptoSharedFilesTabContentImplementation.A08;
                                c31881EuyA052.A0K();
                                c1gbA2N = c31881EuyA052.A2N();
                                C24750yX.A0C(c1gbA2N);
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                    return c1gbA2N;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public int BHg(String str) {
        int i;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "getTabTitleRes");
        try {
            if (str.equals("ARMADILLO_MEDIA") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation", "getTabTitleRes");
                i = 2132033078;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("ARMADILLO_LINKS") && A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation", "getTabTitleRes");
                i = 2132033070;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("ARMADILLO_FILES") || !A00()) {
                    c1ye.A00();
                    return 0;
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation", "getTabTitleRes");
                i = 2132033069;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            return i;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public boolean Bb1(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "isScrolledToTop");
        try {
            if (!str.equals("ARMADILLO_MEDIA") || !A02()) {
                c1ye.A00();
                return false;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation", "isScrolledToTop");
            try {
                try {
                    return !(this.A0F.A0B.A02() != null ? AbstractC22354AkF.A1Z(r0) : false);
                } finally {
                    C18P.A18(c1ye);
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public void BeJ(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "loadMore");
        try {
            try {
                try {
                    if (!str.equals("ARMADILLO_MEDIA") || !A02()) {
                        if (str.equals("ARMADILLO_LINKS") && A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.sharedcontent.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation", "loadMore");
                            this.A0E.A02();
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation", "loadMore");
                    this.A0F.A05();
                    C18P.A18(c1ye);
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public void D8A(String str, boolean z) {
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "shouldMakeMediaViewReadOnly");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC30158EAs
    public void DDu(LifecycleOwner lifecycleOwner) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "subscribe");
        try {
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation", "subscribe");
                    try {
                        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A0F;
                        advancedCryptoSharedMediaTabContentImplementation.A0I.A07(advancedCryptoSharedMediaTabContentImplementation.A03, AdvancedCryptoSharedMediaTabContentImplementation.A0l);
                        if (!C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V)) {
                            AdvancedCryptoSharedMediaTabContentImplementation.A01(lifecycleOwner, advancedCryptoSharedMediaTabContentImplementation);
                        }
                        LiveData liveDataA06 = advancedCryptoSharedMediaTabContentImplementation.A0C.A06();
                        liveDataA06.observe(lifecycleOwner, new DGK(8, advancedCryptoSharedMediaTabContentImplementation, liveDataA06, lifecycleOwner));
                        DGL.A00(lifecycleOwner, advancedCryptoSharedMediaTabContentImplementation.A0F.A00, E1U.A00, MinidumpReader.MODULE_FULL_SIZE);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation", "subscribe");
                    AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = this.A0E;
                    advancedCryptoSharedLinksTabContentImplementation.A0C.A07(advancedCryptoSharedLinksTabContentImplementation.A01, AdvancedCryptoSharedLinksTabContentImplementation.A0L);
                    LiveData liveDataA062 = advancedCryptoSharedLinksTabContentImplementation.A09.A06();
                    liveDataA062.observe(lifecycleOwner, new DGK(7, advancedCryptoSharedLinksTabContentImplementation, liveDataA062, lifecycleOwner));
                }
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation", "subscribe");
                    AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = this.A0D;
                    advancedCryptoSharedFilesTabContentImplementation.A0C.A07(advancedCryptoSharedFilesTabContentImplementation.A02, AdvancedCryptoSharedFilesTabContentImplementation.A0G);
                    LiveData liveDataA063 = advancedCryptoSharedFilesTabContentImplementation.A09.A06();
                    liveDataA063.observe(lifecycleOwner, new DGK(6, advancedCryptoSharedFilesTabContentImplementation, liveDataA063, lifecycleOwner));
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public void DHE() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "unsubscribe");
        try {
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation", "unsubscribe");
                    try {
                        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A0F;
                        advancedCryptoSharedMediaTabContentImplementation.A0F.A00();
                        advancedCryptoSharedMediaTabContentImplementation.A0C.A09();
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation", "unsubscribe");
                    this.A0E.A09.A09();
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
