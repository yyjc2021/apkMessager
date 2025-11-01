package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import kotlin.jvm.functions.Function2;

/* renamed from: X.S5e */
/* loaded from: classes11.dex */
public final class C56410S5e extends AbstractC58722TbZ implements UCK, UCQ, UCT, UCP {
    public int A00;
    public Function2 A01;
    public boolean A02;
    public boolean A03;

    public static int A00(C56410S5e c56410S5e) {
        return c56410S5e.A0G().ordinal();
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x006b A[PHI: r11
      0x006b: PHI (r11v2 X.TxW) = (r11v1 X.TxW), (r11v1 X.TxW), (r11v4 X.TxW) binds: [B:135:0x0041, B:137:0x0045, B:147:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:214:? A[LOOP:2: B:132:0x003a->B:214:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A01(C56410S5e c56410S5e, int i) {
        AbstractC58722TbZ abstractC58722TbZA00;
        TV7 tv7;
        int iA00 = A00(c56410S5e);
        if (iA00 != 0 && iA00 != 2) {
            if (iA00 == 1) {
                C56410S5e c56410S5eA01 = TSR.A01(c56410S5e);
                if (c56410S5eA01 != null) {
                    return AbstractC58462THf.A00(c56410S5eA01, i);
                }
                throw AnonymousClass001.A0L("ActiveParent with no focused child");
            }
            if (iA00 != 3) {
                throw C18N.A16();
            }
            AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
            if (!abstractC58722TbZ.A09) {
                AbstractC58463THh.A01("visitAncestors called on an unattached node");
                throw C0RU.createAndThrow();
            }
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
            C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
            loop0: while (true) {
                if (c58734TblA02 == null) {
                    abstractC58722TbZA00 = null;
                    break;
                }
                if (TV7.A00(c58734TblA02, 1024) != 0) {
                    while (abstractC58722TbZ2 != null) {
                        if ((abstractC58722TbZ2.A01 & 1024) != 0) {
                            abstractC58722TbZA00 = abstractC58722TbZ2;
                            C59779TxW c59779TxWA0V = null;
                            while (!(abstractC58722TbZA00 instanceof C56410S5e)) {
                                if ((abstractC58722TbZA00.A01 & 1024) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                    int i2 = 0;
                                    for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                        if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                abstractC58722TbZA00 = abstractC58722TbZ3;
                                            } else {
                                                c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                                c59779TxWA0V.A0E(abstractC58722TbZ3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                    if (abstractC58722TbZA00 == null) {
                                        break;
                                    }
                                } else {
                                    abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                                    if (abstractC58722TbZA00 == null) {
                                    }
                                }
                            }
                            break loop0;
                        }
                        abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                    }
                }
                c58734TblA02 = c58734TblA02.A0F();
                abstractC58722TbZ2 = (c58734TblA02 == null || (tv7 = c58734TblA02.A0a) == null) ? null : tv7.A04;
            }
            C56410S5e c56410S5e2 = (C56410S5e) abstractC58722TbZA00;
            if (c56410S5e2 != null) {
                int iA002 = A00(c56410S5e2);
                if (iA002 != 0) {
                    if (iA002 == 2) {
                        return C0RG.A01;
                    }
                    if (iA002 == 1) {
                        return A01(c56410S5e2, i);
                    }
                    if (iA002 != 3) {
                        throw C18N.A16();
                    }
                    Integer numA01 = A01(c56410S5e2, i);
                    if (numA01 != C0RG.A00 && numA01 != null) {
                        return numA01;
                    }
                }
                if (!c56410S5e2.A02) {
                    c56410S5e2.A02 = true;
                    try {
                        C58648TaL c58648TaLA0F = c56410S5e2.A0F();
                        SZ5 sz5 = new SZ5();
                        C58647TaK c58647TaKA01 = TVU.A01(c56410S5e2);
                        C56410S5e c56410S5e3 = c58647TaKA01.A04;
                        c58648TaLA0F.A08.invoke(sz5);
                        C56410S5e c56410S5e4 = c58647TaKA01.A04;
                        if (c56410S5e3 != c56410S5e4 && c56410S5e4 != null) {
                            return C0RG.A0C;
                        }
                    } finally {
                        c56410S5e2.A02 = false;
                    }
                }
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0093 A[PHI: r4
      0x0093: PHI (r4v2 X.TxW) = (r4v1 X.TxW), (r4v1 X.TxW), (r4v4 X.TxW) binds: [B:99:0x0069, B:101:0x006d, B:111:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0059 A[EDGE_INSN: B:125:0x0059->B:91:0x0059 BREAK  A[LOOP:0: B:83:0x0044->B:128:0x0044], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[LOOP:2: B:95:0x005f->B:137:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C58648TaL A0F() {
        String str;
        C58648TaL c58648TaL = new C58648TaL();
        c58648TaL.A0A = this.A00 == 0 ? !AnonymousClass001.A1P(((C57298Skl) ((A8S) ((InterfaceC21860Abf) AbstractC57405Smj.A00(TRj.A04, this))).A00.getValue()).A00, 1) : false;
        AbstractC58722TbZ abstractC58722TbZ = super.A03;
        if (abstractC58722TbZ.A09) {
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ;
            C58734Tbl c58734TblA02 = TVU.A02(this);
            if (c58734TblA02 != null) {
                loop0: while (true) {
                    if (TV7.A00(c58734TblA02, 3072) != 0) {
                        while (abstractC58722TbZ2 != null) {
                            int i = abstractC58722TbZ2.A01;
                            if ((i & 3072) != 0) {
                                if (abstractC58722TbZ2 != abstractC58722TbZ && (i & 1024) != 0) {
                                    break loop0;
                                }
                                if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                                    AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ2;
                                    C59779TxW c59779TxWA0V = null;
                                    while (!(abstractC58722TbZA00 instanceof UCM)) {
                                        if ((abstractC58722TbZA00.A01 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                            int i2 = 0;
                                            for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                                if ((abstractC58722TbZ3.A01 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
                                                        abstractC58722TbZA00 = abstractC58722TbZ3;
                                                    } else {
                                                        c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                        abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                                        c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                    }
                                                }
                                            }
                                            if (i2 == 1) {
                                            }
                                            if (abstractC58722TbZA00 == null) {
                                                break;
                                            }
                                        } else {
                                            abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                                            if (abstractC58722TbZA00 == null) {
                                            }
                                        }
                                    }
                                    str = "applyFocusProperties called on wrong node";
                                    break loop0;
                                }
                                continue;
                            }
                            abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                        }
                        c58734TblA02 = c58734TblA02.A0F();
                        if (c58734TblA02 != null) {
                            break;
                        }
                        TV7 tv7 = c58734TblA02.A0a;
                        abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
                    } else {
                        c58734TblA02 = c58734TblA02.A0F();
                        if (c58734TblA02 != null) {
                        }
                    }
                }
            }
            return c58648TaL;
        }
        str = "visitAncestors called on an unattached node";
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public EnumC56820SXi A0G() {
        C56410S5e c56410S5e;
        if (this.A09 && (c56410S5e = TVU.A01(this).A04) != null) {
            if (this == c56410S5e) {
                return EnumC56820SXi.A02;
            }
            if (c56410S5e.A09) {
                AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
                if (!abstractC58722TbZ.A09) {
                    AbstractC58463THh.A01("visitAncestors called on an unattached node");
                    throw C0RU.createAndThrow();
                }
                AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
                C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
                if (c58734TblA02 != null) {
                    while (true) {
                        if (TV7.A00(c58734TblA02, 1024) != 0) {
                            while (abstractC58722TbZ2 != null) {
                                if ((abstractC58722TbZ2.A01 & 1024) != 0) {
                                    AbstractC58722TbZ abstractC58722TbZA0W = abstractC58722TbZ2;
                                    C59779TxW c59779TxWA0V = null;
                                    do {
                                        if (abstractC58722TbZA0W instanceof C56410S5e) {
                                            if (this == abstractC58722TbZA0W) {
                                                return EnumC56820SXi.A03;
                                            }
                                        } else if ((abstractC58722TbZA0W.A01 & 1024) != 0 && (abstractC58722TbZA0W instanceof AbstractC56408S5c)) {
                                            int i = 0;
                                            for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA0W).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                                if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        abstractC58722TbZA0W = abstractC58722TbZ3;
                                                    } else {
                                                        c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                        abstractC58722TbZA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA0W);
                                                        c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        abstractC58722TbZA0W = TVU.A00(c59779TxWA0V);
                                    } while (abstractC58722TbZA0W != null);
                                }
                                abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                            }
                        }
                        c58734TblA02 = c58734TblA02.A0F();
                        if (c58734TblA02 == null) {
                            break;
                        }
                        TV7 tv7 = c58734TblA02.A0a;
                        abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
                    }
                }
            }
        }
        return EnumC56820SXi.A05;
    }

    public final void A0H() {
        int iA00 = A00(this);
        if (iA00 != 0 && iA00 != 2) {
            if (iA00 != 1 && iA00 != 3) {
                throw C18N.A16();
            }
            return;
        }
        C03G c03g = new C03G();
        AbstractC57411Smp.A00(this, new L73(0, this, c03g));
        Object obj = c03g.element;
        if (obj == null) {
            C24750yX.A0O("focusProperties");
            throw C0RU.createAndThrow();
        }
        if (((C58648TaL) ((U66) obj)).A0A) {
            return;
        }
        TVU.A01(this).AFW(8, true, true);
    }

    public final void A0I(U7c u7c, U7c u7c2) {
        String str;
        Function2 function2;
        C58647TaK c58647TaKA01 = TVU.A01(this);
        C56410S5e c56410S5e = c58647TaKA01.A04;
        if (!C24750yX.areEqual(u7c, u7c2) && (function2 = this.A01) != null) {
            function2.invoke(u7c, u7c2);
        }
        AbstractC58722TbZ abstractC58722TbZ = super.A03;
        if (abstractC58722TbZ.A09) {
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ;
            C58734Tbl c58734TblA02 = TVU.A02(this);
            if (c58734TblA02 == null) {
                return;
            }
            loop0: while (true) {
                if (TV7.A00(c58734TblA02, 5120) != 0) {
                    while (abstractC58722TbZ2 != null) {
                        int i = abstractC58722TbZ2.A01;
                        if ((i & 5120) != 0) {
                            if (abstractC58722TbZ2 != abstractC58722TbZ && (i & 1024) != 0) {
                                return;
                            }
                            if ((i & 4096) != 0) {
                                AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ2;
                                C59779TxW c59779TxWA0V = null;
                                do {
                                    if (abstractC58722TbZA00 instanceof UCL) {
                                        if (c56410S5e == c58647TaKA01.A04) {
                                            str = "onFocusEvent called on wrong node";
                                            break loop0;
                                        }
                                    } else if ((abstractC58722TbZA00.A01 & 4096) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                        int i2 = 0;
                                        for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                            if ((abstractC58722TbZ3.A01 & 4096) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC58722TbZA00 = abstractC58722TbZ3;
                                                } else {
                                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                    if (abstractC58722TbZA00 != null) {
                                                        c59779TxWA0V.A0E(abstractC58722TbZA00);
                                                        abstractC58722TbZA00 = null;
                                                    }
                                                    c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                                } while (abstractC58722TbZA00 != null);
                            } else {
                                continue;
                            }
                        }
                        abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                    }
                }
                c58734TblA02 = c58734TblA02.A0F();
                if (c58734TblA02 == null) {
                    return;
                }
                TV7 tv7 = c58734TblA02.A0a;
                abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
            }
        } else {
            str = "visitAncestors called on an unattached node";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60091U7l
    public /* synthetic */ Object AhW(C57099Sdq c57099Sdq) {
        return AbstractC57404Smi.A00(this, c57099Sdq);
    }

    @Override // p000X.UCK
    public /* synthetic */ AbstractC57284SkI B83() {
        return C56449S6y.A00;
    }

    @Override // p000X.UCT
    public void CIA() {
        A0H();
    }

    /* JADX WARN: Removed duplicated region for block: B:317:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01b2 A[Catch: all -> 0x01fe, TryCatch #0 {all -> 0x01fe, blocks: (B:204:0x0008, B:207:0x0018, B:362:0x01f9, B:363:0x01fd, B:216:0x002f, B:218:0x003c, B:221:0x0045, B:226:0x0059, B:228:0x0067, B:230:0x006f, B:233:0x0077, B:236:0x007f, B:238:0x0083, B:239:0x0086, B:240:0x008b, B:242:0x0090, B:244:0x0094, B:246:0x009c, B:248:0x00a1, B:252:0x00a9, B:254:0x00af, B:255:0x00b3, B:256:0x00b6, B:260:0x00be, B:261:0x00c1, B:263:0x00c7, B:265:0x00cb, B:268:0x00d1, B:270:0x00df, B:272:0x00e9, B:275:0x00f1, B:278:0x00f8, B:281:0x00fe, B:283:0x0108, B:305:0x0144, B:285:0x010e, B:288:0x0116, B:290:0x011b, B:292:0x011f, B:294:0x0127, B:296:0x012c, B:300:0x0134, B:302:0x013a, B:303:0x013e, B:304:0x0141, B:309:0x014e, B:310:0x0151, B:312:0x0157, B:314:0x015b, B:322:0x016e, B:329:0x0184, B:330:0x0189, B:332:0x0196, B:335:0x01a0, B:337:0x01a8, B:338:0x01b2, B:341:0x01bd, B:346:0x01cb, B:347:0x01cd, B:345:0x01c8, B:348:0x01d5, B:350:0x01d9, B:318:0x0164, B:360:0x01f1), top: B:367:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01bb A[ADDED_TO_REGION, LOOP:9: B:340:0x01bb->B:347:0x01cd, LOOP_START, PHI: r4
      0x01bb: PHI (r4v3 int) = (r4v2 int), (r4v4 int) binds: [B:339:0x01b9, B:347:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x01d5 A[Catch: all -> 0x01fe, TryCatch #0 {all -> 0x01fe, blocks: (B:204:0x0008, B:207:0x0018, B:362:0x01f9, B:363:0x01fd, B:216:0x002f, B:218:0x003c, B:221:0x0045, B:226:0x0059, B:228:0x0067, B:230:0x006f, B:233:0x0077, B:236:0x007f, B:238:0x0083, B:239:0x0086, B:240:0x008b, B:242:0x0090, B:244:0x0094, B:246:0x009c, B:248:0x00a1, B:252:0x00a9, B:254:0x00af, B:255:0x00b3, B:256:0x00b6, B:260:0x00be, B:261:0x00c1, B:263:0x00c7, B:265:0x00cb, B:268:0x00d1, B:270:0x00df, B:272:0x00e9, B:275:0x00f1, B:278:0x00f8, B:281:0x00fe, B:283:0x0108, B:305:0x0144, B:285:0x010e, B:288:0x0116, B:290:0x011b, B:292:0x011f, B:294:0x0127, B:296:0x012c, B:300:0x0134, B:302:0x013a, B:303:0x013e, B:304:0x0141, B:309:0x014e, B:310:0x0151, B:312:0x0157, B:314:0x015b, B:322:0x016e, B:329:0x0184, B:330:0x0189, B:332:0x0196, B:335:0x01a0, B:337:0x01a8, B:338:0x01b2, B:341:0x01bd, B:346:0x01cb, B:347:0x01cd, B:345:0x01c8, B:348:0x01d5, B:350:0x01d9, B:318:0x0164, B:360:0x01f1), top: B:367:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x01d9 A[Catch: all -> 0x01fe, TryCatch #0 {all -> 0x01fe, blocks: (B:204:0x0008, B:207:0x0018, B:362:0x01f9, B:363:0x01fd, B:216:0x002f, B:218:0x003c, B:221:0x0045, B:226:0x0059, B:228:0x0067, B:230:0x006f, B:233:0x0077, B:236:0x007f, B:238:0x0083, B:239:0x0086, B:240:0x008b, B:242:0x0090, B:244:0x0094, B:246:0x009c, B:248:0x00a1, B:252:0x00a9, B:254:0x00af, B:255:0x00b3, B:256:0x00b6, B:260:0x00be, B:261:0x00c1, B:263:0x00c7, B:265:0x00cb, B:268:0x00d1, B:270:0x00df, B:272:0x00e9, B:275:0x00f1, B:278:0x00f8, B:281:0x00fe, B:283:0x0108, B:305:0x0144, B:285:0x010e, B:288:0x0116, B:290:0x011b, B:292:0x011f, B:294:0x0127, B:296:0x012c, B:300:0x0134, B:302:0x013a, B:303:0x013e, B:304:0x0141, B:309:0x014e, B:310:0x0151, B:312:0x0157, B:314:0x015b, B:322:0x016e, B:329:0x0184, B:330:0x0189, B:332:0x0196, B:335:0x01a0, B:337:0x01a8, B:338:0x01b2, B:341:0x01bd, B:346:0x01cb, B:347:0x01cd, B:345:0x01c8, B:348:0x01d5, B:350:0x01d9, B:318:0x0164, B:360:0x01f1), top: B:367:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01e4 A[EDGE_INSN: B:394:0x01e4->B:353:0x01e4 BREAK  A[LOOP:8: B:334:0x019e->B:337:0x01a8], EDGE_INSN: B:397:0x01e4->B:353:0x01e4 BREAK  A[LOOP:9: B:340:0x01bb->B:347:0x01cd]] */
    @Override // p000X.UCQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CrJ(int i) {
        C59779TxW c59779TxWA02;
        int i2;
        int i3;
        Object[] objArr;
        Boolean boolValueOf;
        int i4;
        C0T6.A01("FocusTransactions:requestFocus", 1840959349);
        try {
            boolean z = false;
            if (A0F().A0A) {
                int iIntValue = A01(this, i).intValue();
                if (iIntValue == 0) {
                    C58647TaK c58647TaKA01 = TVU.A01(this);
                    C56410S5e c56410S5e = c58647TaKA01.A04;
                    EnumC56820SXi enumC56820SXiA0G = A0G();
                    boolean z2 = true;
                    if (c56410S5e == this) {
                        A0I(enumC56820SXiA0G, enumC56820SXiA0G);
                    } else if (c56410S5e != null || TVU.A01(this).A06.CrV()) {
                        if (c56410S5e != null) {
                            c59779TxWA02 = C59779TxW.A02(new C56410S5e[16]);
                            AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
                            if (abstractC58722TbZ.A09) {
                                AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
                                C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
                                if (c58734TblA02 != null) {
                                    while (true) {
                                        if (TV7.A00(c58734TblA02, 1024) != 0) {
                                            while (abstractC58722TbZ2 != null) {
                                                if ((abstractC58722TbZ2.A01 & 1024) != 0) {
                                                    C59779TxW c59779TxWA01 = null;
                                                    AbstractC58722TbZ abstractC58722TbZA00 = abstractC58722TbZ2;
                                                    do {
                                                        if (abstractC58722TbZA00 instanceof C56410S5e) {
                                                            c59779TxWA02.A0E(abstractC58722TbZA00);
                                                        } else if ((abstractC58722TbZA00.A01 & 1024) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                                            int i5 = 0;
                                                            for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                                                if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                                                    i5++;
                                                                    if (i5 == 1) {
                                                                        abstractC58722TbZA00 = abstractC58722TbZ3;
                                                                    } else {
                                                                        if (c59779TxWA01 == null) {
                                                                            c59779TxWA01 = C59779TxW.A01();
                                                                        }
                                                                        if (abstractC58722TbZA00 != null) {
                                                                            c59779TxWA01.A0E(abstractC58722TbZA00);
                                                                            abstractC58722TbZA00 = null;
                                                                        }
                                                                        c59779TxWA01.A0E(abstractC58722TbZ3);
                                                                    }
                                                                }
                                                            }
                                                            if (i5 != 1) {
                                                            }
                                                        }
                                                        abstractC58722TbZA00 = TVU.A00(c59779TxWA01);
                                                    } while (abstractC58722TbZA00 != null);
                                                }
                                                abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                                            }
                                        }
                                        c58734TblA02 = c58734TblA02.A0F();
                                        if (c58734TblA02 == null) {
                                            break;
                                        }
                                        TV7 tv7 = c58734TblA02.A0a;
                                        abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
                                    }
                                }
                            }
                            AbstractC58463THh.A01("visitAncestors called on an unattached node");
                            throw C0RU.createAndThrow();
                        }
                        c59779TxWA02 = null;
                        C59779TxW c59779TxWA022 = C59779TxW.A02(new C56410S5e[16]);
                        AbstractC58722TbZ abstractC58722TbZ4 = super.A03;
                        if (abstractC58722TbZ4.A09) {
                            AbstractC58722TbZ abstractC58722TbZ5 = abstractC58722TbZ4.A04;
                            C58734Tbl c58734TblA022 = TVU.A02(this);
                            boolean z3 = true;
                            if (c58734TblA022 != null) {
                                while (true) {
                                    if (TV7.A00(c58734TblA022, 1024) != 0) {
                                        while (abstractC58722TbZ5 != null) {
                                            if ((abstractC58722TbZ5.A01 & 1024) != 0) {
                                                AbstractC58722TbZ abstractC58722TbZA002 = abstractC58722TbZ5;
                                                C59779TxW c59779TxWA012 = null;
                                                do {
                                                    if (abstractC58722TbZA002 instanceof C56410S5e) {
                                                        if (c59779TxWA02 == null || (boolValueOf = Boolean.valueOf(c59779TxWA02.A0G(abstractC58722TbZA002))) == null || !boolValueOf.booleanValue()) {
                                                            c59779TxWA022.A0E(abstractC58722TbZA002);
                                                        }
                                                        if (abstractC58722TbZA002 == c56410S5e) {
                                                            z3 = false;
                                                        }
                                                    } else if ((abstractC58722TbZA002.A01 & 1024) != 0 && (abstractC58722TbZA002 instanceof AbstractC56408S5c)) {
                                                        int i6 = 0;
                                                        for (AbstractC58722TbZ abstractC58722TbZ6 = ((AbstractC56408S5c) abstractC58722TbZA002).A00; abstractC58722TbZ6 != null; abstractC58722TbZ6 = abstractC58722TbZ6.A02) {
                                                            if ((abstractC58722TbZ6.A01 & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    abstractC58722TbZA002 = abstractC58722TbZ6;
                                                                } else {
                                                                    if (c59779TxWA012 == null) {
                                                                        c59779TxWA012 = C59779TxW.A01();
                                                                    }
                                                                    if (abstractC58722TbZA002 != null) {
                                                                        c59779TxWA012.A0E(abstractC58722TbZA002);
                                                                        abstractC58722TbZA002 = null;
                                                                    }
                                                                    c59779TxWA012.A0E(abstractC58722TbZ6);
                                                                }
                                                            }
                                                        }
                                                        if (i6 != 1) {
                                                        }
                                                    }
                                                    abstractC58722TbZA002 = TVU.A00(c59779TxWA012);
                                                } while (abstractC58722TbZA002 != null);
                                            }
                                            abstractC58722TbZ5 = abstractC58722TbZ5.A04;
                                        }
                                    }
                                    c58734TblA022 = c58734TblA022.A0F();
                                    if (c58734TblA022 == null) {
                                        break;
                                    }
                                    TV7 tv72 = c58734TblA022.A0a;
                                    abstractC58722TbZ5 = tv72 != null ? tv72.A04 : null;
                                }
                                if (z3) {
                                    if (c56410S5e != null) {
                                        i2 = 1;
                                        z2 = false;
                                        if (!AbstractC58462THf.A01(c56410S5e, false)) {
                                        }
                                    } else {
                                        i2 = 1;
                                    }
                                    AbstractC57411Smp.A00(this, new C56252Rz4(this, 0));
                                    int iA00 = A00(this);
                                    if (iA00 != 0 && iA00 != 2) {
                                        if (iA00 != i2 && iA00 != 3) {
                                            throw C18N.A16();
                                        }
                                        ((AndroidComposeView) TVU.A05(this)).A0a.Cvy(this);
                                    }
                                    if (c59779TxWA02 != null) {
                                        int i7 = c59779TxWA02.A00 - i2;
                                        Object[] objArr2 = c59779TxWA02.A01;
                                        if (i7 < objArr2.length) {
                                            while (i7 >= 0) {
                                                C56410S5e c56410S5e2 = (C56410S5e) objArr2[i7];
                                                if (c58647TaKA01.A04 != this) {
                                                    break;
                                                }
                                                c56410S5e2.A0I(EnumC56820SXi.A03, EnumC56820SXi.A05);
                                                i7--;
                                            }
                                            i3 = c59779TxWA022.A00 - 1;
                                            objArr = c59779TxWA022.A01;
                                            if (i3 >= objArr.length) {
                                                while (i3 >= 0) {
                                                    C56410S5e c56410S5e3 = (C56410S5e) objArr[i3];
                                                    if (c58647TaKA01.A04 != this) {
                                                        break;
                                                    }
                                                    c56410S5e3.A0I(c56410S5e3 == c56410S5e ? EnumC56820SXi.A02 : EnumC56820SXi.A05, EnumC56820SXi.A03);
                                                    i3--;
                                                }
                                                if (c58647TaKA01.A04 != this) {
                                                    z2 = false;
                                                    A0I(enumC56820SXiA0G, EnumC56820SXi.A02);
                                                    if (c58647TaKA01.A04 == this) {
                                                        z2 = true;
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                            } else if (c58647TaKA01.A04 != this) {
                                            }
                                        } else {
                                            i3 = c59779TxWA022.A00 - 1;
                                            objArr = c59779TxWA022.A01;
                                            if (i3 >= objArr.length) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        AbstractC58463THh.A01("visitAncestors called on an unattached node");
                        throw C0RU.createAndThrow();
                    }
                    z = z2;
                } else if (iIntValue == 2) {
                    z = true;
                } else if (iIntValue != 1 && iIntValue != 3) {
                    throw C18N.A16();
                }
                i4 = -2059306303;
            } else {
                i4 = -663298621;
            }
            C0T6.A00(i4);
            return z;
        } catch (Throwable th) {
            C0T6.A00(298814974);
            throw th;
        }
    }
}
