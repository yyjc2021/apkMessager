package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import org.pytorch.executorch.Module;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Mf4 {
    /* JADX WARN: Removed duplicated region for block: B:168:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00cd A[Catch: all -> 0x0291, TryCatch #0 {all -> 0x0291, blocks: (B:144:0x002c, B:146:0x0030, B:148:0x0037, B:150:0x003b, B:164:0x008b, B:166:0x008f, B:169:0x0095, B:171:0x009a, B:173:0x009e, B:174:0x00a4, B:176:0x00a8, B:178:0x00ae, B:180:0x00ba, B:182:0x00bf, B:262:0x0290, B:183:0x00c7, B:185:0x00cd, B:187:0x00d7, B:189:0x00dd, B:191:0x00ea, B:192:0x00f2, B:194:0x00ff, B:196:0x0105, B:197:0x0120, B:199:0x0123, B:200:0x0130, B:202:0x0138, B:203:0x013d, B:205:0x0141, B:207:0x0145, B:208:0x0196, B:210:0x019c, B:212:0x01a4, B:213:0x01a9, B:214:0x01b2, B:216:0x01c0, B:218:0x01ca, B:220:0x01d8, B:222:0x01e0, B:224:0x01ee, B:226:0x01f6, B:231:0x0214, B:233:0x021a, B:261:0x0289, B:228:0x01fb, B:229:0x0204, B:230:0x020d, B:234:0x0220, B:236:0x0224, B:238:0x0228, B:240:0x0233, B:242:0x0237, B:245:0x023e, B:247:0x0253, B:249:0x0257, B:250:0x025c, B:252:0x0262, B:253:0x0267, B:254:0x026d, B:255:0x0274, B:256:0x027b, B:151:0x0042, B:152:0x0044, B:162:0x0088), top: B:266:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0224 A[Catch: all -> 0x0291, TryCatch #0 {all -> 0x0291, blocks: (B:144:0x002c, B:146:0x0030, B:148:0x0037, B:150:0x003b, B:164:0x008b, B:166:0x008f, B:169:0x0095, B:171:0x009a, B:173:0x009e, B:174:0x00a4, B:176:0x00a8, B:178:0x00ae, B:180:0x00ba, B:182:0x00bf, B:262:0x0290, B:183:0x00c7, B:185:0x00cd, B:187:0x00d7, B:189:0x00dd, B:191:0x00ea, B:192:0x00f2, B:194:0x00ff, B:196:0x0105, B:197:0x0120, B:199:0x0123, B:200:0x0130, B:202:0x0138, B:203:0x013d, B:205:0x0141, B:207:0x0145, B:208:0x0196, B:210:0x019c, B:212:0x01a4, B:213:0x01a9, B:214:0x01b2, B:216:0x01c0, B:218:0x01ca, B:220:0x01d8, B:222:0x01e0, B:224:0x01ee, B:226:0x01f6, B:231:0x0214, B:233:0x021a, B:261:0x0289, B:228:0x01fb, B:229:0x0204, B:230:0x020d, B:234:0x0220, B:236:0x0224, B:238:0x0228, B:240:0x0233, B:242:0x0237, B:245:0x023e, B:247:0x0253, B:249:0x0257, B:250:0x025c, B:252:0x0262, B:253:0x0267, B:254:0x026d, B:255:0x0274, B:256:0x027b, B:151:0x0042, B:152:0x0044, B:162:0x0088), top: B:266:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x026d A[Catch: all -> 0x0291, TryCatch #0 {all -> 0x0291, blocks: (B:144:0x002c, B:146:0x0030, B:148:0x0037, B:150:0x003b, B:164:0x008b, B:166:0x008f, B:169:0x0095, B:171:0x009a, B:173:0x009e, B:174:0x00a4, B:176:0x00a8, B:178:0x00ae, B:180:0x00ba, B:182:0x00bf, B:262:0x0290, B:183:0x00c7, B:185:0x00cd, B:187:0x00d7, B:189:0x00dd, B:191:0x00ea, B:192:0x00f2, B:194:0x00ff, B:196:0x0105, B:197:0x0120, B:199:0x0123, B:200:0x0130, B:202:0x0138, B:203:0x013d, B:205:0x0141, B:207:0x0145, B:208:0x0196, B:210:0x019c, B:212:0x01a4, B:213:0x01a9, B:214:0x01b2, B:216:0x01c0, B:218:0x01ca, B:220:0x01d8, B:222:0x01e0, B:224:0x01ee, B:226:0x01f6, B:231:0x0214, B:233:0x021a, B:261:0x0289, B:228:0x01fb, B:229:0x0204, B:230:0x020d, B:234:0x0220, B:236:0x0224, B:238:0x0228, B:240:0x0233, B:242:0x0237, B:245:0x023e, B:247:0x0253, B:249:0x0257, B:250:0x025c, B:252:0x0262, B:253:0x0267, B:254:0x026d, B:255:0x0274, B:256:0x027b, B:151:0x0042, B:152:0x0044, B:162:0x0088), top: B:266:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x027b A[Catch: all -> 0x0291, TRY_LEAVE, TryCatch #0 {all -> 0x0291, blocks: (B:144:0x002c, B:146:0x0030, B:148:0x0037, B:150:0x003b, B:164:0x008b, B:166:0x008f, B:169:0x0095, B:171:0x009a, B:173:0x009e, B:174:0x00a4, B:176:0x00a8, B:178:0x00ae, B:180:0x00ba, B:182:0x00bf, B:262:0x0290, B:183:0x00c7, B:185:0x00cd, B:187:0x00d7, B:189:0x00dd, B:191:0x00ea, B:192:0x00f2, B:194:0x00ff, B:196:0x0105, B:197:0x0120, B:199:0x0123, B:200:0x0130, B:202:0x0138, B:203:0x013d, B:205:0x0141, B:207:0x0145, B:208:0x0196, B:210:0x019c, B:212:0x01a4, B:213:0x01a9, B:214:0x01b2, B:216:0x01c0, B:218:0x01ca, B:220:0x01d8, B:222:0x01e0, B:224:0x01ee, B:226:0x01f6, B:231:0x0214, B:233:0x021a, B:261:0x0289, B:228:0x01fb, B:229:0x0204, B:230:0x020d, B:234:0x0220, B:236:0x0224, B:238:0x0228, B:240:0x0233, B:242:0x0237, B:245:0x023e, B:247:0x0253, B:249:0x0257, B:250:0x025c, B:252:0x0262, B:253:0x0267, B:254:0x026d, B:255:0x0274, B:256:0x027b, B:151:0x0042, B:152:0x0044, B:162:0x0088), top: B:266:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46107LqW A00(FbUserSession fbUserSession, Function1 function1) {
        C46107LqW c46107LqWA0I;
        String str;
        InterfaceC50837Of7 interfaceC50837Of7;
        InterfaceC50837Of7 interfaceC50837Of72;
        C24750yX.A0G(fbUserSession, 0);
        C46308Lw7 c46308Lw7 = new C46308Lw7();
        c46308Lw7.A01 = (MWV) C1C7.A02(null, fbUserSession, 132601);
        c46308Lw7.A00 = (N25) C1C7.A02(null, fbUserSession, 132713);
        function1.invoke(c46308Lw7);
        C5GU c5gu = ((MVP) c46308Lw7).A01;
        if (c5gu != null) {
            c5gu.A01("predictor_create_start");
        }
        try {
            MWV mwv = c46308Lw7.A01;
            if (mwv == null) {
                return AbstractC44810L6p.A0P(null, "Executorch Voltron loader not provided!", false);
            }
            if (c46308Lw7.A06) {
                c46107LqWA0I = mwv.A00(((MVP) c46308Lw7).A01);
            } else {
                C5GU c5gu2 = ((MVP) c46308Lw7).A01;
                synchronized (mwv) {
                    try {
                        MWW mww = mwv.A00;
                        C22377Akd c22377Akd = new C22377Akd(mwv, 32);
                        C47938Mqp c47938Mqp = mww.A00;
                        C02B c02b = C02A.A03;
                        c46107LqWA0I = c02b.A00().A08(c47938Mqp.A01) ? c02b.A00().A07(c47938Mqp.A01) ? AbstractC44811L6q.A0I(C0Es.A00, null) : C47938Mqp.A00(c47938Mqp, EnumC60882pR.A05, c22377Akd) : AbstractC44810L6p.A0P(C0Es.A00, "Voltron modules not downloaded", false);
                        if (c5gu2 != null) {
                            c5gu2.A01("voltron_load_end");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (c46107LqWA0I == null) {
                str = "Failed to load Executorch Voltron module";
            } else {
                if (c46107LqWA0I.A02) {
                    C5GU c5gu3 = ((MVP) c46308Lw7).A01;
                    if (c5gu3 != null) {
                        c5gu3.A01("voltron_load_end");
                    }
                    if (c46308Lw7.A05) {
                        N25 n25 = c46308Lw7.A00;
                        InterfaceC50837Of7 interfaceC50837Of73 = ((MVP) c46308Lw7).A00;
                        if (interfaceC50837Of73 != null) {
                            C46107LqW c46107LqWA01 = n25.A01(C24750yX.A07(interfaceC50837Of73));
                            if (!c46107LqWA01.A02) {
                                return AbstractC44811L6q.A0H(c46107LqWA01, null, false);
                            }
                            N25 n252 = c46308Lw7.A00;
                            interfaceC50837Of7 = ((MVP) c46308Lw7).A00;
                            if (interfaceC50837Of7 == null) {
                                String strA02 = n252.A02(interfaceC50837Of7);
                                if (strA02.length() == 0) {
                                    InterfaceC50837Of7 interfaceC50837Of74 = ((MVP) c46308Lw7).A00;
                                    if (interfaceC50837Of74 != null) {
                                        return AbstractC44810L6p.A0P(null, AbstractC10760Rg.A0Z("Model file is not found for ", N67.A00(interfaceC50837Of74)), false);
                                    }
                                    C24750yX.A0O("useCaseConfig");
                                } else {
                                    Module module = Module.$redex_init_class;
                                    File fileA0G = AnonymousClass001.A0G(strA02);
                                    if (!fileA0G.canRead() || !fileA0G.isFile()) {
                                        throw AbstractC10760Rg.A06("Cannot load model path ", strA02);
                                    }
                                    Module module2 = new Module();
                                    module2.mLock = new ReentrantLock();
                                    module2.mHybridData = Module.initHybrid(strA02, 1, 0);
                                    String[] methods = module2.getMethods();
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    for (String str2 : methods) {
                                        mapA0w.put(str2, new C47463MiX());
                                    }
                                    module2.mMethodMetadata = mapA0w;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C5GU c5gu4 = ((MVP) c46308Lw7).A01;
                                    if (c5gu4 != null) {
                                        c5gu4.A01("executorch_model_load_end");
                                    }
                                    if (c46308Lw7.A03 != null) {
                                        interfaceC50837Of72 = ((MVP) c46308Lw7).A00;
                                        if (interfaceC50837Of72 == null) {
                                            OWX owx = c46308Lw7.A02;
                                            if (owx != null) {
                                                MR0 mr0 = new MR0();
                                                mr0.A01 = module2;
                                                mr0.A00 = owx;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                OU4 ou4 = c46308Lw7.A03;
                                                if (ou4 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                C17700kr c17700kr = C17700kr.A00;
                                                List list = c46308Lw7.A04;
                                                if (list == null) {
                                                    list = c17700kr;
                                                }
                                                C24750yX.A0G(c17700kr, 4);
                                                C46948MXp c46948MXp = new C46948MXp();
                                                c46948MXp.A00 = interfaceC50837Of72;
                                                c46948MXp.A01 = mr0;
                                                c46948MXp.A02 = ou4;
                                                c46948MXp.A03 = c17700kr;
                                                c46948MXp.A04 = list;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C5GU c5gu5 = ((MVP) c46308Lw7).A01;
                                                if (c5gu5 != null) {
                                                    c5gu5.A01("predictor_create_end");
                                                }
                                                return AbstractC44810L6p.A0P(c46948MXp, null, true);
                                            }
                                            C24750yX.A0O("mlBackendSpec");
                                        } else {
                                            C24750yX.A0O("useCaseConfig");
                                        }
                                    } else {
                                        InterfaceC50837Of7 interfaceC50837Of75 = ((MVP) c46308Lw7).A00;
                                        if (interfaceC50837Of75 != null) {
                                            String strBKE = interfaceC50837Of75.BKE();
                                            MR2 mr2 = n252.A02;
                                            String strA01 = N67.A01(interfaceC50837Of75, strBKE);
                                            C24750yX.A0G(strA01, 0);
                                            InterfaceC056402f interfaceC056402f = mr2.A00;
                                            String str3 = mr2.A01;
                                            C24750yX.A0G(str3, 0);
                                            String string = interfaceC056402f.getString(AbstractC10760Rg.A0b(str3, strA01, '_'), "");
                                            C24750yX.A0C(string);
                                            File fileA0G2 = AnonymousClass001.A0G(string);
                                            Charset charset = AnonymousClass062.A05;
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            C0KJ.A02(fileA0G2, charset, new C24940yw(arrayListA0t, 3));
                                            NtI ntI = new NtI();
                                            MP8 mp8 = new MP8();
                                            mp8.A00 = true;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            ntI.A04 = mp8;
                                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                                            Iterator it = arrayListA0t.iterator();
                                            int i = 0;
                                            while (it.hasNext()) {
                                                Object next = it.next();
                                                int i2 = i + 1;
                                                if (i < 0) {
                                                    AbstractC16250gj.A1L();
                                                    break;
                                                }
                                                linkedHashMapA10.put(next, C18N.A0l(i));
                                                i = i2;
                                            }
                                            ntI.A05 = linkedHashMapA10;
                                            ntI.A00 = 512;
                                            Long l = (Long) linkedHashMapA10.get("[UNK]");
                                            if (l != null) {
                                                long jLongValue = l.longValue();
                                                if (jLongValue >= 0) {
                                                    ntI.A03 = jLongValue;
                                                    Long l2 = (Long) ntI.A05.get("[CLS]");
                                                    if (l2 != null) {
                                                        long jLongValue2 = l2.longValue();
                                                        if (jLongValue2 >= 0) {
                                                            ntI.A01 = jLongValue2;
                                                            Long l3 = (Long) ntI.A05.get("[SEP]");
                                                            if (l3 != null) {
                                                                long jLongValue3 = l3.longValue();
                                                                if (jLongValue3 >= 0) {
                                                                    ntI.A02 = jLongValue3;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    c46308Lw7.A03 = ntI;
                                                                    C5GU c5gu6 = ((MVP) c46308Lw7).A01;
                                                                    if (c5gu6 != null) {
                                                                        c5gu6.A01("tokenizer_load_end");
                                                                    }
                                                                    interfaceC50837Of72 = ((MVP) c46308Lw7).A00;
                                                                    if (interfaceC50837Of72 == null) {
                                                                    }
                                                                }
                                                            }
                                                            throw new OK3("SEP token ID not found");
                                                        }
                                                    }
                                                    throw new OK3("CLS token ID not found");
                                                }
                                            }
                                            throw new OK3("Unknown token ID not found");
                                        }
                                        C24750yX.A0O("useCaseConfig");
                                    }
                                }
                            } else {
                                C24750yX.A0O("useCaseConfig");
                            }
                        } else {
                            C24750yX.A0O("useCaseConfig");
                        }
                    } else {
                        N25 n2522 = c46308Lw7.A00;
                        interfaceC50837Of7 = ((MVP) c46308Lw7).A00;
                        if (interfaceC50837Of7 == null) {
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                str = c46107LqWA0I.A01;
                if (str == null) {
                }
            }
            return AbstractC44810L6p.A0P(null, str, false);
        } catch (Throwable th2) {
            return AbstractC44810L6p.A0P(null, th2.getMessage(), false);
        }
    }
}
