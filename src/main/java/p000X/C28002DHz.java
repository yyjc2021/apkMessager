package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.SharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.links.tabcontent.SharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHz */
/* loaded from: classes6.dex */
public final class C28002DHz implements InterfaceC30158EAs {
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
    public CKB A0A;
    public CZT A0B;
    public User A0C;
    public List A0D;
    public SharedFilesTabContentImplementation A0E;
    public SharedLinksTabContentImplementation A0F;
    public SharedMediaTabContentImplementation A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;

    public static void A00(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.sharedcontent.media.tabcontent.SharedMediaTabContentImplementation", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00e7 A[Catch: Exception -> 0x00f3, all -> 0x00f9, TryCatch #2 {Exception -> 0x00f3, blocks: (B:54:0x0012, B:56:0x0016, B:58:0x001c, B:72:0x0051, B:74:0x005f, B:76:0x00e9, B:75:0x00e7, B:59:0x0021, B:61:0x0027, B:63:0x002b, B:64:0x0030, B:70:0x0049, B:67:0x0036, B:69:0x0046, B:80:0x00ef, B:81:0x00f2), top: B:95:0x0012, outer: #1 }] */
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
            c1ye.A02("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharedcontent.plugins.files.SharedcontentFilesKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC26059CQc.A00;
                        if (i2 != i || (bool = AbstractC26059CQc.A01) == null) {
                            if (AbstractC26059CQc.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.sharedcontent.files.SharedcontentFilesKillSwitch");
                                try {
                                    try {
                                        AbstractC26059CQc.A01 = true;
                                        AbstractC26059CQc.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC26059CQc.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        List list = this.A0D;
                        C24750yX.A0G(list, 0);
                        if (list.contains(SharedFilesTabContentImplementation.A0G)) {
                            C41681s6 c41681s6 = this.A06;
                            ThreadKey threadKey = this.A07;
                            User user = this.A0C;
                            C27465CvZ c27465CvZ = this.A09;
                            AbstractC89334Eq abstractC89334Eq = this.A03;
                            C0X0 c0x0 = this.A02;
                            CZT czt = this.A0B;
                            FbUserSession fbUserSession = this.A04;
                            C24750yX.A0G(c41681s6, 1);
                            AbstractC22363AkO.A0u(2, threadKey, c27465CvZ, abstractC89334Eq, c0x0);
                            AbstractC22360AkL.A1Q(czt, fbUserSession);
                            SharedFilesTabContentImplementation sharedFilesTabContentImplementation = new SharedFilesTabContentImplementation();
                            sharedFilesTabContentImplementation.A08 = c41681s6;
                            sharedFilesTabContentImplementation.A0B = threadKey;
                            sharedFilesTabContentImplementation.A0F = user;
                            sharedFilesTabContentImplementation.A0C = c27465CvZ;
                            sharedFilesTabContentImplementation.A01 = abstractC89334Eq;
                            sharedFilesTabContentImplementation.A00 = c0x0;
                            sharedFilesTabContentImplementation.A0D = czt;
                            sharedFilesTabContentImplementation.A02 = fbUserSession;
                            sharedFilesTabContentImplementation.A0E = new C27007CnJ(sharedFilesTabContentImplementation);
                            sharedFilesTabContentImplementation.A09 = new C52082Sn();
                            sharedFilesTabContentImplementation.A07 = C273318u.A00(148008);
                            sharedFilesTabContentImplementation.A06 = C273318u.A00(69122);
                            sharedFilesTabContentImplementation.A04 = C273518x.A00(101072);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            sharedFilesTabContentImplementation.A05 = C27791Ba.A00(contextA00, 68367);
                            sharedFilesTabContentImplementation.A03 = C273318u.A00(98420);
                            AbstractC272018e.A05(82914);
                            sharedFilesTabContentImplementation.A0A = D0N.A00(contextA00, fbUserSession, threadKey, user, AbstractC93734aB.A0y("FILE"));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0E = sharedFilesTabContentImplementation;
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

    /* JADX WARN: Removed duplicated region for block: B:74:0x00d9 A[Catch: Exception -> 0x00e5, all -> 0x00eb, TryCatch #3 {Exception -> 0x00e5, blocks: (B:53:0x0012, B:55:0x0016, B:57:0x001c, B:71:0x0051, B:73:0x005f, B:75:0x00db, B:74:0x00d9, B:58:0x0021, B:60:0x0027, B:62:0x002b, B:63:0x0030, B:69:0x0049, B:66:0x0036, B:68:0x0046, B:79:0x00e1, B:80:0x00e4), top: B:94:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharedcontent.plugins.links.SharedcontentLinksKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC26060CQd.A00;
                        if (i2 != i || (bool = AbstractC26060CQd.A01) == null) {
                            if (AbstractC26060CQd.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.sharedcontent.links.SharedcontentLinksKillSwitch");
                                try {
                                    try {
                                        AbstractC26060CQd.A01 = true;
                                        AbstractC26060CQd.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC26060CQd.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        List list = this.A0D;
                        C24750yX.A0G(list, 0);
                        if (list.contains(SharedLinksTabContentImplementation.A0E)) {
                            C41681s6 c41681s6 = this.A06;
                            ThreadKey threadKey = this.A07;
                            User user = this.A0C;
                            C27465CvZ c27465CvZ = this.A09;
                            AbstractC89334Eq abstractC89334Eq = this.A03;
                            CZT czt = this.A0B;
                            FbUserSession fbUserSession = this.A04;
                            C24750yX.A0G(c41681s6, 1);
                            AbstractC22363AkO.A0u(2, threadKey, c27465CvZ, abstractC89334Eq, czt);
                            C24750yX.A0G(fbUserSession, 7);
                            SharedLinksTabContentImplementation sharedLinksTabContentImplementation = new SharedLinksTabContentImplementation();
                            sharedLinksTabContentImplementation.A06 = c41681s6;
                            sharedLinksTabContentImplementation.A09 = threadKey;
                            sharedLinksTabContentImplementation.A0D = user;
                            sharedLinksTabContentImplementation.A0A = c27465CvZ;
                            sharedLinksTabContentImplementation.A00 = abstractC89334Eq;
                            sharedLinksTabContentImplementation.A0B = czt;
                            sharedLinksTabContentImplementation.A01 = fbUserSession;
                            sharedLinksTabContentImplementation.A0C = new DQO(sharedLinksTabContentImplementation);
                            sharedLinksTabContentImplementation.A07 = new C52082Sn();
                            sharedLinksTabContentImplementation.A05 = C273318u.A00(81978);
                            sharedLinksTabContentImplementation.A04 = C273318u.A00(69122);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            sharedLinksTabContentImplementation.A03 = C27791Ba.A00(contextA00, 68367);
                            sharedLinksTabContentImplementation.A02 = C273318u.A00(98420);
                            AbstractC272018e.A05(82914);
                            sharedLinksTabContentImplementation.A08 = D0N.A00(contextA00, fbUserSession, threadKey, user, C18N.A0c());
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0F = sharedLinksTabContentImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0I = obj;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:75:0x014c A[Catch: Exception -> 0x0158, all -> 0x015e, TryCatch #1 {Exception -> 0x0158, blocks: (B:54:0x0012, B:56:0x0016, B:58:0x001c, B:72:0x0051, B:74:0x005f, B:76:0x014e, B:75:0x014c, B:59:0x0021, B:61:0x0027, B:63:0x002b, B:64:0x0030, B:70:0x0049, B:67:0x0036, B:69:0x0046, B:80:0x0154, B:81:0x0157), top: B:94:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.sharedcontent.media.tabcontent.SharedMediaTabContentImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharedcontent.plugins.media.SharedcontentMediaKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC26061CQe.A00;
                        if (i2 != i || (bool = AbstractC26061CQe.A01) == null) {
                            if (AbstractC26061CQe.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.sharedcontent.media.SharedcontentMediaKillSwitch");
                                try {
                                    try {
                                        AbstractC26061CQe.A01 = true;
                                        AbstractC26061CQe.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC26061CQe.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        List list = this.A0D;
                        C24750yX.A0G(list, 0);
                        if (list.contains(SharedMediaTabContentImplementation.A0T)) {
                            C41681s6 c41681s6 = this.A06;
                            ThreadKey threadKey = this.A07;
                            User user = this.A0C;
                            C27465CvZ c27465CvZ = this.A09;
                            AbstractC89334Eq abstractC89334Eq = this.A03;
                            C0X0 c0x0 = this.A02;
                            CZT czt = this.A0B;
                            CKB ckb = this.A0A;
                            View view = this.A01;
                            FbUserSession fbUserSession = this.A04;
                            C24750yX.A0G(c41681s6, 1);
                            AbstractC22363AkO.A0u(2, threadKey, c27465CvZ, abstractC89334Eq, c0x0);
                            AbstractC22360AkL.A1Q(czt, ckb);
                            C24750yX.A0G(fbUserSession, 10);
                            SharedMediaTabContentImplementation sharedMediaTabContentImplementation = new SharedMediaTabContentImplementation();
                            sharedMediaTabContentImplementation.A09 = c41681s6;
                            sharedMediaTabContentImplementation.A0C = threadKey;
                            sharedMediaTabContentImplementation.A0M = user;
                            sharedMediaTabContentImplementation.A0H = c27465CvZ;
                            sharedMediaTabContentImplementation.A02 = abstractC89334Eq;
                            sharedMediaTabContentImplementation.A01 = c0x0;
                            sharedMediaTabContentImplementation.A0K = czt;
                            sharedMediaTabContentImplementation.A0I = ckb;
                            sharedMediaTabContentImplementation.A00 = view;
                            sharedMediaTabContentImplementation.A03 = fbUserSession;
                            sharedMediaTabContentImplementation.A0N = AnonymousClass001.A0x();
                            sharedMediaTabContentImplementation.A0O = C18170lm.A00;
                            sharedMediaTabContentImplementation.A0J = (C26513Cem) C272118f.A01(83103);
                            sharedMediaTabContentImplementation.A0S = C18N.A1X(C1CO.A03(), 72342998910248347L);
                            sharedMediaTabContentImplementation.A0P = C18N.A1X(C1CO.A03(), 72342998910313884L);
                            sharedMediaTabContentImplementation.A0Q = C18N.A1X(C1CO.A03(), 72342998910379421L);
                            sharedMediaTabContentImplementation.A0L = new C27008CnK(sharedMediaTabContentImplementation);
                            sharedMediaTabContentImplementation.A0A = new C52082Sn();
                            sharedMediaTabContentImplementation.A07 = C273318u.A00(164118);
                            sharedMediaTabContentImplementation.A06 = C273318u.A00(83174);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            sharedMediaTabContentImplementation.A05 = C273318u.A01(contextA00, 68195);
                            sharedMediaTabContentImplementation.A0E = new DQM(sharedMediaTabContentImplementation);
                            sharedMediaTabContentImplementation.A08 = C273318u.A00(148006);
                            sharedMediaTabContentImplementation.A04 = C273318u.A00(98420);
                            AbstractC272018e.A05(82914);
                            sharedMediaTabContentImplementation.A0B = D0N.A00(contextA00, fbUserSession, threadKey, user, AbstractC93734aB.A0y("PHOTO_AND_VIDEO"));
                            C273418w.A0G(sharedMediaTabContentImplementation.A07);
                            Cy5 cy5 = new Cy5(contextA00, threadKey);
                            sharedMediaTabContentImplementation.A0F = cy5;
                            cy5.A01();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = sharedMediaTabContentImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e2) {
                    this.A0J = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00d0 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0131 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0143 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x016d A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0257 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x025d A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0290 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02e2 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02f4 A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031d A[Catch: Exception -> 0x03a1, all -> 0x03a3, TryCatch #2 {Exception -> 0x03a1, blocks: (B:145:0x0026, B:147:0x002c, B:148:0x0072, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:269:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0397 A[Catch: all -> 0x03ac, PHI: r2 r4
      0x0397: PHI (r2v85 long) = (r2v22 long), (r2v67 long), (r2v88 long) binds: [B:253:0x038e, B:255:0x0395, B:151:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0397: PHI (r4v20 X.1GB) = (r4v3 X.1GB), (r4v15 X.1GB), (r4v22 X.1GB) binds: [B:253:0x038e, B:255:0x0395, B:151:0x007e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x03ac, blocks: (B:140:0x0011, B:142:0x001d, B:144:0x0023, B:149:0x0076, B:256:0x0397, B:262:0x03a4, B:263:0x03a7, B:152:0x0080, B:154:0x0088, B:156:0x008e, B:254:0x038f, B:195:0x01d8, B:197:0x01e0, B:199:0x01e6, B:251:0x0386, B:145:0x0026, B:147:0x002c, B:148:0x0072, B:260:0x03a2, B:157:0x0096, B:159:0x00a3, B:161:0x00af, B:164:0x00b5, B:166:0x00c1, B:168:0x00c5, B:175:0x010c, B:179:0x0127, B:180:0x0129, B:182:0x0131, B:183:0x0139, B:185:0x0143, B:170:0x00d0, B:171:0x00d8, B:173:0x00de, B:163:0x00b3, B:186:0x016d, B:188:0x0193, B:190:0x0197, B:191:0x019b, B:193:0x01ab, B:194:0x01ad, B:200:0x01ee, B:202:0x01fb, B:204:0x0203, B:205:0x020b, B:207:0x0211, B:210:0x0217, B:212:0x0223, B:214:0x0227, B:216:0x0232, B:218:0x0240, B:220:0x0257, B:221:0x0259, B:235:0x02d8, B:236:0x02da, B:238:0x02e2, B:239:0x02ea, B:241:0x02f4, B:222:0x025d, B:223:0x0265, B:225:0x026b, B:226:0x0290, B:227:0x0298, B:229:0x029e, B:209:0x0215, B:242:0x031d, B:244:0x0343, B:246:0x0347, B:247:0x034b, B:249:0x035b, B:250:0x035d), top: B:270:0x0011, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.common.collect.ImmutableList$Builder] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0kr] */
    @Override // p000X.InterfaceC30158EAs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ALK(MigColorScheme migColorScheme, String str) {
        C1GB c1gbA2N;
        ThreadSummary threadSummary;
        long j;
        List<SharedMedia> list;
        ?? A1R;
        ImmutableList immutableListA01;
        ThreadSummary threadSummary2;
        ThreadSummary threadSummary3;
        List<C23948BRz> list2;
        ImmutableList immutableListA012;
        ThreadSummary threadSummary4;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "createPageContent");
        ThreadCustomization threadCustomizationBIp = null;
        try {
            try {
                try {
                    if (str.equals("MEDIA") && A03()) {
                        A00(c1ye, "createPageContent", atomicIntegerA15);
                        SharedMediaTabContentImplementation sharedMediaTabContentImplementation = this.A0G;
                        if (sharedMediaTabContentImplementation.A0S) {
                            C29975E3q c29975E3qA01 = C29975E3q.A01(sharedMediaTabContentImplementation, 22);
                            C22371AkX c22371AkX = new C22371AkX(9, C29975E3q.A01(sharedMediaTabContentImplementation, 23), sharedMediaTabContentImplementation);
                            Set set = sharedMediaTabContentImplementation.A0N;
                            Set set2 = sharedMediaTabContentImplementation.A0O;
                            boolean z = sharedMediaTabContentImplementation.A0Q;
                            boolean z2 = sharedMediaTabContentImplementation.A0P;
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
                            c1gbA2N = AbstractC165607oQ.A0X(AbstractC165607oQ.A0V(c25063Bps, sharedMediaTabContentImplementation.A09), SharedMediaTabContentImplementation.A00(sharedMediaTabContentImplementation, migColorScheme));
                        } else {
                            c1gbA2N = SharedMediaTabContentImplementation.A00(sharedMediaTabContentImplementation, migColorScheme);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("LINKS") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation", "createPageContent");
                        SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A0F;
                        LiveData liveData = sharedLinksTabContentImplementation.A08.A01;
                        if (liveData.mObservers.A00 > 0) {
                            C28099DLt c28099DLt = (C28099DLt) liveData.getValue();
                            ImmutableList.Builder builder = ImmutableList.builder();
                            if (c28099DLt == null || (list2 = c28099DLt.A00) == null) {
                                list2 = C17700kr.A00;
                            }
                            ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) sharedLinksTabContentImplementation.A08.A02.getValue();
                            if (threadSummaryDataModel == null || (threadSummary4 = threadSummaryDataModel.A00) == null) {
                                ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                                for (C23948BRz c23948BRz : list2) {
                                    arrayListA1R.add(new C23948BRz((Uri) c23948BRz.A03, (Uri) c23948BRz.A02, (Boolean) false, c23948BRz.A05, c23948BRz.A04, c23948BRz.A00));
                                }
                                list2 = arrayListA1R;
                                C27417Cuh c27417Cuh = (C27417Cuh) C273418w.A0D(sharedLinksTabContentImplementation.A05);
                                AbstractC165607oQ.A1O(sharedLinksTabContentImplementation.A06);
                                builder.addAll(c27417Cuh.A00(sharedLinksTabContentImplementation.A0C, migColorScheme, list2));
                                if ("LOADING".equals(c28099DLt == null ? c28099DLt.A01 : null)) {
                                    builder.add((Object) new C109195Ao(migColorScheme));
                                }
                                immutableListA012 = C1C4.A01(builder);
                                if (immutableListA012.isEmpty()) {
                                    C31881Euy c31881EuyA05 = C32014Exa.A05(sharedLinksTabContentImplementation.A06);
                                    c31881EuyA05.A2R(sharedLinksTabContentImplementation.A01);
                                    AbstractC22363AkO.A1N(c31881EuyA05, immutableListA012);
                                    AbstractC22355AkG.A1H(c31881EuyA05, C29975E3q.A01(sharedLinksTabContentImplementation, 18));
                                    AbstractC89334Eq abstractC89334Eq = sharedLinksTabContentImplementation.A00;
                                    C32014Exa c32014Exa = c31881EuyA05.A01;
                                    c32014Exa.A02 = abstractC89334Eq;
                                    c32014Exa.A04 = sharedLinksTabContentImplementation.A07;
                                    c1gbA2N = c31881EuyA05.A2N();
                                    C24750yX.A0C(c1gbA2N);
                                } else {
                                    C41681s6 c41681s6 = sharedLinksTabContentImplementation.A06;
                                    BZU bzuA05 = C25388Bvo.A05(c41681s6);
                                    bzuA05.A2Q(sharedLinksTabContentImplementation.A01);
                                    bzuA05.A2P(2132029153);
                                    Context contextA00 = C41681s6.A00(c41681s6);
                                    User user = sharedLinksTabContentImplementation.A0D;
                                    ThreadKey threadKey = sharedLinksTabContentImplementation.A09;
                                    LiveData liveData2 = sharedLinksTabContentImplementation.A08.A02;
                                    ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) liveData2.getValue();
                                    if (threadSummaryDataModel2 != null && (threadSummary3 = threadSummaryDataModel2.A00) != null) {
                                        threadCustomizationBIp = threadSummary3.BIp();
                                    }
                                    C37991kY c37991kY = (C37991kY) C273418w.A0D(sharedLinksTabContentImplementation.A02);
                                    ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) liveData2.getValue();
                                    bzuA05.A2S(AbstractC26512Cel.A00(contextA00, c37991kY, threadKey, threadCustomizationBIp, threadSummaryDataModel3 != null ? threadSummaryDataModel3.A00 : null, user, 2132029154, 2132029157, 2132029156, 2132029155));
                                    bzuA05.A2R(migColorScheme);
                                    c1gbA2N = bzuA05.A2N();
                                    C24750yX.A0C(c1gbA2N);
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else {
                                C273418w.A0G(sharedLinksTabContentImplementation.A03);
                                if (!C182088hX.A00(threadSummary4)) {
                                }
                                C27417Cuh c27417Cuh2 = (C27417Cuh) C273418w.A0D(sharedLinksTabContentImplementation.A05);
                                AbstractC165607oQ.A1O(sharedLinksTabContentImplementation.A06);
                                builder.addAll(c27417Cuh2.A00(sharedLinksTabContentImplementation.A0C, migColorScheme, list2));
                                if ("LOADING".equals(c28099DLt == null ? c28099DLt.A01 : null)) {
                                }
                                immutableListA012 = C1C4.A01(builder);
                                if (immutableListA012.isEmpty()) {
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    } else {
                        if (!str.equals("FILES") || !A01()) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation", "createPageContent");
                        SharedFilesTabContentImplementation sharedFilesTabContentImplementation = this.A0E;
                        MediatorLiveData mediatorLiveData = sharedFilesTabContentImplementation.A0A.A03;
                        if (mediatorLiveData.mObservers.A00 <= 0) {
                            C41681s6 c41681s62 = sharedFilesTabContentImplementation.A08;
                            BZU bzuA052 = C25388Bvo.A05(c41681s62);
                            bzuA052.A2Q(sharedFilesTabContentImplementation.A02);
                            bzuA052.A2P(2132029148);
                            Context contextA002 = C41681s6.A00(c41681s62);
                            User user2 = sharedFilesTabContentImplementation.A0F;
                            ThreadKey threadKey2 = sharedFilesTabContentImplementation.A0B;
                            LiveData liveData3 = sharedFilesTabContentImplementation.A0A.A02;
                            ThreadSummaryDataModel threadSummaryDataModel4 = (ThreadSummaryDataModel) liveData3.getValue();
                            if (threadSummaryDataModel4 != null && (threadSummary = threadSummaryDataModel4.A00) != null) {
                                threadCustomizationBIp = threadSummary.BIp();
                            }
                            C37991kY c37991kY2 = (C37991kY) C273418w.A0D(sharedFilesTabContentImplementation.A03);
                            ThreadSummaryDataModel threadSummaryDataModel5 = (ThreadSummaryDataModel) liveData3.getValue();
                            bzuA052.A2S(AbstractC26512Cel.A00(contextA002, c37991kY2, threadKey2, threadCustomizationBIp, threadSummaryDataModel5 != null ? threadSummaryDataModel5.A00 : null, user2, 2132029149, 2132029152, 2132029151, 2132029150));
                            bzuA052.A2R(migColorScheme);
                            c1gbA2N = bzuA052.A2N();
                            C24750yX.A0C(c1gbA2N);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            ImmutableMap immutableMap = (ImmutableMap) mediatorLiveData.getValue();
                            SharedMediaDataModel sharedMediaDataModel = immutableMap != null ? (SharedMediaDataModel) immutableMap.get("FILE") : null;
                            ?? Builder = ImmutableList.builder();
                            if (sharedMediaDataModel == null || (list = sharedMediaDataModel.A00) == null) {
                                list = C17700kr.A00;
                            }
                            ThreadSummaryDataModel threadSummaryDataModel6 = (ThreadSummaryDataModel) sharedFilesTabContentImplementation.A0A.A02.getValue();
                            if (threadSummaryDataModel6 == null || (threadSummary2 = threadSummaryDataModel6.A00) == null) {
                                ArrayList arrayListA1R2 = AnonymousClass177.A1R(list);
                                for (SharedMedia sharedMedia : list) {
                                    arrayListA1R2.add(new SharedMedia(sharedMedia.A02, sharedMedia.A03, sharedMedia.A05, sharedMedia.A04, sharedMedia.A06, sharedMedia.A07, sharedMedia.A01, false));
                                }
                                list = arrayListA1R2;
                                C273418w.A0G(sharedFilesTabContentImplementation.A07);
                                FbUserSession fbUserSession = sharedFilesTabContentImplementation.A02;
                                AbstractC165607oQ.A1O(sharedFilesTabContentImplementation.A08);
                                C27007CnJ c27007CnJ = sharedFilesTabContentImplementation.A0E;
                                AbstractC93764aE.A0k(0, fbUserSession, list, c27007CnJ);
                                if (list.isEmpty()) {
                                    A1R = AnonymousClass177.A1R(list);
                                    for (SharedMedia sharedMedia2 : list) {
                                        MediaResource mediaResource = sharedMedia2.A03;
                                        C24750yX.A0C(mediaResource);
                                        C27009CnL c27009CnL = new C27009CnL(c27007CnJ);
                                        boolean z3 = sharedMedia2.A08;
                                        C109055Aa c109055Aa = new C109055Aa();
                                        c109055Aa.A02 = mediaResource;
                                        c109055Aa.A01 = migColorScheme;
                                        c109055Aa.A00 = c27009CnL;
                                        c109055Aa.A03 = z3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        A1R.add(c109055Aa);
                                    }
                                } else {
                                    A1R = C17700kr.A00;
                                }
                                Builder.addAll(A1R);
                                if ("LOADING".equals(sharedMediaDataModel == null ? sharedMediaDataModel.A03 : null)) {
                                    Builder.add(new C109195Ao(migColorScheme));
                                }
                                immutableListA01 = C1C4.A01(Builder);
                                if (immutableListA01.isEmpty()) {
                                    C31881Euy c31881EuyA052 = C32014Exa.A05(sharedFilesTabContentImplementation.A08);
                                    c31881EuyA052.A2R(sharedFilesTabContentImplementation.A02);
                                    AbstractC22363AkO.A1N(c31881EuyA052, immutableListA01);
                                    AbstractC22355AkG.A1H(c31881EuyA052, C29975E3q.A01(sharedFilesTabContentImplementation, 16));
                                    AbstractC89334Eq abstractC89334Eq2 = sharedFilesTabContentImplementation.A01;
                                    C32014Exa c32014Exa2 = c31881EuyA052.A01;
                                    c32014Exa2.A02 = abstractC89334Eq2;
                                    c32014Exa2.A04 = sharedFilesTabContentImplementation.A09;
                                    c1gbA2N = c31881EuyA052.A2N();
                                    C24750yX.A0C(c1gbA2N);
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            } else {
                                C273418w.A0G(sharedFilesTabContentImplementation.A05);
                                if (!C182088hX.A00(threadSummary2) || !((GLG) C273418w.A0D(sharedFilesTabContentImplementation.A04)).A02()) {
                                }
                                C273418w.A0G(sharedFilesTabContentImplementation.A07);
                                FbUserSession fbUserSession2 = sharedFilesTabContentImplementation.A02;
                                AbstractC165607oQ.A1O(sharedFilesTabContentImplementation.A08);
                                C27007CnJ c27007CnJ2 = sharedFilesTabContentImplementation.A0E;
                                AbstractC93764aE.A0k(0, fbUserSession2, list, c27007CnJ2);
                                if (list.isEmpty()) {
                                }
                                Builder.addAll(A1R);
                                if ("LOADING".equals(sharedMediaDataModel == null ? sharedMediaDataModel.A03 : null)) {
                                }
                                immutableListA01 = C1C4.A01(Builder);
                                if (immutableListA01.isEmpty()) {
                                }
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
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
            if (str.equals("MEDIA") && A03()) {
                A00(c1ye, "getTabTitleRes", atomicIntegerA15);
                i = 2132033078;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (str.equals("LINKS") && A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation", "getTabTitleRes");
                i = 2132033070;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("FILES") || !A01()) {
                    c1ye.A00();
                    return 0;
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation", "getTabTitleRes");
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
        boolean z;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "isScrolledToTop");
        try {
            try {
                try {
                    if (str.equals("MEDIA") && A03()) {
                        A00(c1ye, "isScrolledToTop", atomicIntegerA15);
                        RecyclerView recyclerViewA02 = this.A0G.A0A.A02();
                        z = !(recyclerViewA02 != null ? AbstractC22354AkF.A1Z(recyclerViewA02) : false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("LINKS") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation", "isScrolledToTop");
                        RecyclerView recyclerViewA022 = this.A0F.A07.A02();
                        z = !(recyclerViewA022 != null ? AbstractC22354AkF.A1Z(recyclerViewA022) : false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("FILES") || !A01()) {
                            c1ye.A00();
                            return false;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation", "isScrolledToTop");
                        RecyclerView recyclerViewA023 = this.A0E.A09.A02();
                        z = !(recyclerViewA023 != null ? AbstractC22354AkF.A1Z(recyclerViewA023) : false);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return z;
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
    public void BeJ(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "loadMore");
        try {
            try {
                try {
                    if (str.equals("MEDIA") && A03()) {
                        A00(c1ye, "loadMore", atomicIntegerA15);
                        SharedMediaTabContentImplementation sharedMediaTabContentImplementation = this.A0G;
                        sharedMediaTabContentImplementation.A0K.A06(sharedMediaTabContentImplementation.A03, EnumC25958CLe.A07);
                        sharedMediaTabContentImplementation.A0B.A01("PHOTO_AND_VIDEO");
                    } else {
                        if (!str.equals("LINKS") || !A02()) {
                            if (str.equals("FILES") && A01()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation", "loadMore");
                                SharedFilesTabContentImplementation sharedFilesTabContentImplementation = this.A0E;
                                sharedFilesTabContentImplementation.A0D.A06(sharedFilesTabContentImplementation.A02, EnumC25958CLe.A05);
                                sharedFilesTabContentImplementation.A0A.A01("FILE");
                            }
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation", "loadMore");
                        SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A0F;
                        sharedLinksTabContentImplementation.A0B.A06(sharedLinksTabContentImplementation.A01, EnumC25958CLe.A06);
                        C26196CYc c26196CYc = sharedLinksTabContentImplementation.A08;
                        CWE cwe = (CWE) AbstractC29061Hl.A06(c26196CYc.A05, 82934);
                        Object value = c26196CYc.A04.getValue();
                        if (value == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ThreadKey threadKey = (ThreadKey) value;
                        synchronized (cwe) {
                            try {
                                C24750yX.A0G(threadKey, 0);
                                C19 c19 = (C19) cwe.A00.get(threadKey);
                                if (c19 != null) {
                                    c19.A01(true);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    C18P.A18(c1ye);
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th2) {
                C18P.A18(c1ye);
                throw th2;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public void D8A(String str, boolean z) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "shouldMakeMediaViewReadOnly");
        try {
            if (str.equals("MEDIA") && A03()) {
                A00(c1ye, "shouldMakeMediaViewReadOnly", atomicIntegerA15);
                try {
                    try {
                        this.A0G.A0R = z;
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC30158EAs
    public void DDu(LifecycleOwner lifecycleOwner) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.sharedcontent.tabcontent.SharedContentTabContentInterfaceSpec", "subscribe");
        try {
            if (A03()) {
                A00(c1ye, "subscribe", atomicIntegerA15);
                try {
                    try {
                        SharedMediaTabContentImplementation sharedMediaTabContentImplementation = this.A0G;
                        sharedMediaTabContentImplementation.A0K.A07(sharedMediaTabContentImplementation.A03, SharedMediaTabContentImplementation.A0T);
                        sharedMediaTabContentImplementation.A0B.A02.observe(lifecycleOwner, new DGE(lifecycleOwner, sharedMediaTabContentImplementation, 11));
                        DGL.A00(lifecycleOwner, sharedMediaTabContentImplementation.A0F.A00, C29975E3q.A01(sharedMediaTabContentImplementation, 25), 111);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation", "subscribe");
                SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A0F;
                sharedLinksTabContentImplementation.A0B.A07(sharedLinksTabContentImplementation.A01, SharedLinksTabContentImplementation.A0E);
                C26196CYc c26196CYc = sharedLinksTabContentImplementation.A08;
                c26196CYc.A01.observe(lifecycleOwner, new DGE(lifecycleOwner, sharedLinksTabContentImplementation, 9));
                DGJ.A01(lifecycleOwner, c26196CYc.A02, sharedLinksTabContentImplementation, 33);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation", "subscribe");
                SharedFilesTabContentImplementation sharedFilesTabContentImplementation = this.A0E;
                sharedFilesTabContentImplementation.A0D.A07(sharedFilesTabContentImplementation.A02, SharedFilesTabContentImplementation.A0G);
                sharedFilesTabContentImplementation.A0A.A02.observe(lifecycleOwner, new DGE(lifecycleOwner, sharedFilesTabContentImplementation, 8));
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
                if (A03()) {
                    A00(c1ye, "unsubscribe", atomicIntegerA15);
                    try {
                        SharedMediaTabContentImplementation sharedMediaTabContentImplementation = this.A0G;
                        sharedMediaTabContentImplementation.A0B.A00();
                        sharedMediaTabContentImplementation.A0F.A00();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.links.tabcontent.SharedLinksTabContentImplementation", "unsubscribe");
                    this.A0F.A08.A00();
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.sharedcontent.files.tabcontent.SharedFilesTabContentImplementation", "unsubscribe");
                    this.A0E.A0A.A00();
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
