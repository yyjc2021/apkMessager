package p000X;

import android.os.Parcelable;
import android.provider.ContactsContract;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.6D5 */
/* loaded from: classes4.dex */
public final class C6D5 {
    public static final C5W0 A07 = new C5W0(null, null, null, null, null, null, null, ConstantsKt.CAMERA_ID_FRONT, "", null, "", null, new HashSet(), 0, 0, 0);
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C6D5(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = C273318u.A03(interfaceC76673fl, 65847);
        this.A05 = C273318u.A03(interfaceC76673fl, 68696);
        this.A03 = C273318u.A03(interfaceC76673fl, 98313);
        this.A01 = C273518x.A00(284);
        this.A02 = C273318u.A03(interfaceC76673fl, 67173);
        this.A06 = C273318u.A03(interfaceC76673fl, 65552);
    }

    public static final int A00(InterfaceC161537hH interfaceC161537hH, String str) {
        Object next;
        boolean zA1W = AbstractC93744aC.A1W(str);
        C02M.A05("ParticipantAdapterUtil.getSenderIndexInNonParticipantList", -2071378756);
        try {
            C112355Oc c112355Oc = (C112355Oc) interfaceC161537hH;
            Iterator it = AbstractC066207a.A09(zA1W ? 1 : 0, C18N.A04(c112355Oc)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (str.equals(AbstractC93734aB.A16(c112355Oc, AnonymousClass001.A01(next), zA1W ? 1 : 0))) {
                    break;
                }
            }
            Integer num = (Integer) next;
            int iIntValue = num != null ? num.intValue() : -1;
            C02M.A00(691920006);
            return iIntValue;
        } catch (Throwable th) {
            C02M.A00(-1202685273);
            throw th;
        }
    }

    public static final int A01(InterfaceC21890AcA interfaceC21890AcA, String str) {
        Object obj;
        Object next;
        int iIntValue;
        User userAwz;
        C24750yX.A0G(str, 1);
        C02M.A05("ParticipantAdapterUtil.getSenderIndexInParticipantList", -715454054);
        try {
            C4BJ c4bj = (C4BJ) C272118f.A01(66262);
            C112345Ob c112345Ob = (C112345Ob) interfaceC21890AcA;
            Iterator it = AbstractC066207a.A09(0, c112345Ob.mResultSet.getCount()).iterator();
            do {
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                iIntValue = ((Number) next).intValue();
                if (str.equals(c112345Ob.mResultSet.getString(iIntValue, 0))) {
                    break;
                }
                userAwz = c4bj.Awz();
            } while (!C24750yX.areEqual(userAwz != null ? userAwz.A1G : null, c112345Ob.mResultSet.getString(iIntValue, 0)));
            obj = next;
            Integer num = (Integer) obj;
            int iIntValue2 = num != null ? num.intValue() : -1;
            C02M.A00(22311983);
            return iIntValue2;
        } catch (Throwable th) {
            C02M.A00(-1485035773);
            throw th;
        }
    }

    private final User A02(InterfaceC21890AcA interfaceC21890AcA, String str, int i, int i2) {
        if (A05(interfaceC21890AcA, i, i2)) {
            return (User) AbstractC272018e.A09(((C6D6) this.A03.A00.get()).A00.A00.A00, 66265);
        }
        C6DE c6de = (C6DE) this.A02.A00.get();
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        C1CP c1cp = new C1CP();
        c1cp.A01(enumC27841Bf, str);
        C0M4 c0m4 = c6de.A00.A00;
        c1cp.A0S = new Name((i2 == 10 || i2 == 11) ? "" : (String) ((C6DG) c0m4.get()).A00.getValue());
        c1cp.A1U = ((C6DG) c0m4.get()).A00(i2);
        return new User(c1cp);
    }

    public static final C5W0 A03(InterfaceC161537hH interfaceC161537hH, C6D5 c6d5, int i, int i2) {
        C5W0 c5w0;
        int i3;
        C02M.A05("ParticipantAdapterUtil.getNonParticipantSenderInList", 1463814952);
        try {
            if (i == -1) {
                c5w0 = A07;
                i3 = -1909956866;
            } else {
                C112355Oc c112355Oc = (C112355Oc) interfaceC161537hH;
                String string = c112355Oc.mResultSet.getString(i, 3);
                if (string == null) {
                    string = ((C6DG) C273418w.A0D(c6d5.A04)).A00(i2);
                }
                String string2 = c112355Oc.mResultSet.getString(i, 0);
                String string3 = c112355Oc.mResultSet.getString(i, 1);
                String str = string3;
                if (string3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String string4 = c112355Oc.mResultSet.getString(i, 2);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C0M4 c0m4 = c6d5.A05.A00;
                c0m4.get();
                if (string2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (string4 != null) {
                    str = string4;
                }
                if (string == null) {
                    C2N6.A07(string, "authorProfPicUrl");
                    throw C0RU.createAndThrow();
                }
                c0m4.get();
                String str2 = null;
                if (string.length() != 0 && string.startsWith(C24750yX.A03(ContactsContract.Contacts.CONTENT_URI))) {
                    c0m4.get();
                    str2 = string;
                }
                c5w0 = new C5W0(null, null, C18N.A0a(string2), null, null, null, str2, string2, string3, null, string, str, hashSetA0x, 0L, 0L, 0L);
                i3 = 515490351;
            }
            C02M.A00(i3);
            return c5w0;
        } catch (Throwable th) {
            C02M.A00(-782035745);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0021, code lost:
    
        if (r6 == null) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A04(InterfaceC21890AcA interfaceC21890AcA, User user, int i, int i2) {
        if (i != -1) {
            ECS ecs = (ECS) interfaceC21890AcA;
            String string = ecs.mResultSet.getString(i, 3);
            if (string == null) {
                if (user == null) {
                    String string2 = ecs.mResultSet.getString(i, 0);
                    C24750yX.A0C(string2);
                    user = A02(interfaceC21890AcA, string2, i, i2);
                }
                C273418w.A0G(this.A05);
                Name name = user.A0a;
                if (name == null || (string = name.displayName) == null || string.length() == 0) {
                    string = (i2 == 10 || i2 == 11) ? "" : (String) ((C6DG) C273418w.A0D(this.A04)).A00.getValue();
                }
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
            }
            return string;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean A05(InterfaceC21890AcA interfaceC21890AcA, int i, int i2) {
        if (i == -1) {
            return false;
        }
        if (7 == i2 || 8 == i2) {
            return C24750yX.areEqual(AbstractC93734aB.A16((ECS) interfaceC21890AcA, i, 0), AbstractC93744aC.A0f(this.A00, 66270));
        }
        C0M4 c0m4 = this.A06.A00;
        if (((InterfaceC90234Iy) c0m4.get()).B40() == null) {
            return ((ECS) interfaceC21890AcA).mResultSet.getBoolean(i, 27);
        }
        ViewerContext viewerContextB40 = ((InterfaceC90234Iy) c0m4.get()).B40();
        if (viewerContextB40 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC272018e.A09(this.A00.A00.A00, 66200);
        ECS ecs = (ECS) interfaceC21890AcA;
        String strA16 = AbstractC93734aB.A16(ecs, i, 0);
        C24750yX.A0C(ecs.mResultSet.getString(i, 1));
        String str = viewerContextB40.mUserId;
        C24750yX.A0C(str);
        return C24750yX.areEqual(strA16, str);
    }

    public final C5W0 A06(InterfaceC21890AcA interfaceC21890AcA, int i) {
        C24750yX.A0G(interfaceC21890AcA, 1);
        C02M.A05("ParticipantAdapterUtil.getThreadViewerParticipant", -1201743290);
        try {
            int count = ((C112345Ob) interfaceC21890AcA).mResultSet.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                if (A05(interfaceC21890AcA, i2, i)) {
                    C5W0 c5w0A07 = A07(interfaceC21890AcA, i2, i);
                    C02M.A00(171497100);
                    return c5w0A07;
                }
            }
            C02M.A00(-2129691734);
            return null;
        } catch (Throwable th) {
            C02M.A00(284433933);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x011b A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0252 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0255 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x027d A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x028a A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x02b9 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x02c4 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0313 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0385 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x03a2 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x03a9 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x03be A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x043d A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0479 A[Catch: all -> 0x049a, TryCatch #0 {all -> 0x049a, blocks: (B:258:0x0014, B:259:0x001b, B:261:0x0031, B:262:0x0038, B:264:0x0047, B:269:0x0053, B:271:0x005e, B:273:0x0067, B:275:0x0071, B:276:0x0075, B:278:0x00a3, B:283:0x00b6, B:297:0x00fa, B:299:0x0104, B:301:0x010c, B:303:0x0113, B:309:0x0122, B:311:0x0128, B:313:0x0130, B:316:0x0141, B:319:0x0153, B:318:0x0147, B:314:0x013b, B:320:0x0158, B:325:0x0183, B:327:0x018e, B:329:0x019d, B:330:0x01a2, B:332:0x01b5, B:334:0x01b9, B:336:0x01bf, B:404:0x027d, B:405:0x0281, B:407:0x028a, B:408:0x0293, B:410:0x02b9, B:412:0x02bd, B:415:0x02c4, B:417:0x02ca, B:418:0x02d3, B:420:0x02f7, B:422:0x02fd, B:423:0x02ff, B:425:0x0313, B:427:0x0319, B:428:0x031b, B:430:0x032f, B:484:0x0429, B:486:0x043d, B:487:0x0441, B:488:0x0444, B:489:0x0448, B:490:0x0449, B:491:0x044e, B:493:0x045e, B:495:0x0464, B:496:0x0469, B:498:0x0479, B:499:0x0482, B:483:0x03be, B:434:0x033c, B:437:0x0342, B:440:0x0348, B:442:0x034d, B:445:0x0353, B:448:0x035a, B:451:0x0361, B:454:0x0368, B:457:0x036f, B:459:0x0374, B:462:0x037b, B:465:0x0382, B:466:0x0385, B:468:0x038a, B:471:0x0391, B:474:0x0398, B:476:0x039e, B:477:0x03a2, B:479:0x03a9, B:397:0x024f, B:399:0x0255, B:398:0x0252, B:339:0x01c5, B:342:0x01cd, B:345:0x01d4, B:348:0x01db, B:350:0x01e1, B:354:0x01ea, B:357:0x01f1, B:359:0x01f7, B:362:0x01ff, B:365:0x0206, B:368:0x020d, B:370:0x0212, B:373:0x0219, B:376:0x0220, B:379:0x0227, B:382:0x022e, B:385:0x0235, B:388:0x023c, B:393:0x0247, B:400:0x0258, B:401:0x0276, B:480:0x03ad, B:482:0x03b8, B:305:0x0118, B:306:0x011b, B:287:0x00d8, B:289:0x00df, B:290:0x00e4, B:295:0x00f0, B:296:0x00f4), top: B:505:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5W0 A07(InterfaceC21890AcA interfaceC21890AcA, int i, int i2) {
        Capabilities capabilitiesA03;
        C2MA c2maA02;
        Integer num;
        C2LD c2ldA00;
        C1CQ c1cq;
        Integer nullableInteger;
        C6DC c6dc;
        String string;
        C5TR c5tr;
        C5W0 c5w0;
        int i3;
        C24750yX.A0G(interfaceC21890AcA, 1);
        C02M.A05("ParticipantAdapterUtil.getParticipantInList", -943746300);
        try {
            if (i == -1) {
                c5w0 = A07;
                i3 = 818598682;
            } else {
                C112345Ob c112345Ob = (C112345Ob) interfaceC21890AcA;
                String string2 = c112345Ob.mResultSet.getString(i, 0);
                C24750yX.A0C(string2);
                User userA02 = A02(interfaceC21890AcA, string2, i, i2);
                if (userA02 == null) {
                    c5w0 = A07;
                    i3 = -2052824079;
                } else {
                    String strA04 = A04(interfaceC21890AcA, userA02, i, i2);
                    String str = strA04;
                    String string3 = c112345Ob.mResultSet.getString(i, 5);
                    if (string3 == null) {
                        Name name = userA02.A0a;
                        if (i2 != 15 && i2 != 16 && name != null && !name.equals(new Name())) {
                            C273418w.A0G(this.A05);
                            str = name.firstName;
                        }
                        string3 = str;
                    }
                    Long nullableLong = c112345Ob.mResultSet.getNullableLong(i, 11);
                    long jLongValue = nullableLong != null ? nullableLong.longValue() : 0L;
                    C4A5 c4a5A03 = C1CO.A03();
                    C0M4 c0m4 = this.A01.A00;
                    C0C9 c0c9 = (C0C9) c0m4.get();
                    String string4 = c112345Ob.mResultSet.getString(i, 9);
                    String string5 = c112345Ob.mResultSet.getString(i, 10);
                    Long lValueOf = Long.valueOf(jLongValue);
                    if (((C0C9) c0m4.get()).A05(jLongValue)) {
                        boolean z = ((MobileConfigUnsafeContext) c4a5A03).Ac4(72342036837048479L);
                        String strA042 = c0c9.A04(lValueOf, string4, string5, z);
                        String string6 = c112345Ob.mResultSet.getString(i, 4);
                        Integer nullableInteger2 = c112345Ob.mResultSet.getNullableInteger(i, 22);
                        Long nullableLong2 = c112345Ob.mResultSet.getNullableLong(i, 28);
                        if (nullableInteger2 == null && nullableLong2 == null) {
                            capabilitiesA03 = null;
                        } else {
                            C1DG c1dg = Capabilities.A01;
                            long[] jArr = new long[2];
                            jArr[0] = nullableInteger2 != null ? nullableInteger2.intValue() : 0L;
                            jArr[1] = nullableLong2 != null ? nullableLong2.longValue() : 0L;
                            capabilitiesA03 = c1dg.A03(jArr);
                        }
                        if (c112345Ob.mResultSet.getNullableInteger(i, 8) != null) {
                            Integer nullableInteger3 = c112345Ob.mResultSet.getNullableInteger(i, 8);
                            if (nullableInteger3 == null) {
                                c2maA02 = C2MA.NOT_BLOCKED;
                            } else {
                                int iIntValue = nullableInteger3.intValue();
                                if (iIntValue == 2) {
                                    c2maA02 = C2MA.FULLY_BLOCKED;
                                } else if (iIntValue == 1) {
                                    c2maA02 = C2MA.BLOCKED_ON_MESSENGER;
                                }
                            }
                        } else {
                            c2maA02 = null;
                        }
                        if (strA042 == null) {
                            PicSquare picSquareA04 = userA02.A04();
                            strA042 = (picSquareA04 == null || picSquareA04.mPicSquareUrlsWithSizes.isEmpty()) ? userA02.A06() : picSquareA04.mPicSquareUrlsWithSizes.get(0).url;
                            if (strA042 == null || strA042.length() == 0) {
                                strA042 = ((C6DG) C273418w.A0D(this.A04)).A00(i2);
                            }
                            C273418w.A0G(this.A05);
                        }
                        int integer = c112345Ob.mResultSet.getInteger(i, 63);
                        EnumC182658ij enumC182658ijA01 = C5SX.A01(c112345Ob.mResultSet.getLong(i, 23));
                        HashSet hashSet = new HashSet();
                        C0M4 c0m42 = this.A05.A00;
                        c0m42.get();
                        String str2 = userA02.A17;
                        if (str2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (strA04 != null) {
                            c0m42.get();
                            String str3 = null;
                            if (strA042.length() != 0) {
                                String string7 = ContactsContract.Contacts.CONTENT_URI.toString();
                                C24750yX.A0C(string7);
                                if (strA042.startsWith(string7)) {
                                    c0m42.get();
                                    str3 = strA042;
                                }
                            }
                            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, str2);
                            Integer nullableInteger4 = c112345Ob.mResultSet.getNullableInteger(i, 13);
                            if (nullableInteger4 == null) {
                                num = !userA02.A05 ? !userA02.A0D() ? !userA02.A07 ? null : C0RG.A0E : C0RG.A0j : C0RG.A0B;
                                if (c2maA02 == null) {
                                    c2maA02 = userA02.A02();
                                }
                                if (!hashSet.contains("blockedByViewerStatus")) {
                                    HashSet hashSet2 = new HashSet(hashSet);
                                    hashSet = hashSet2;
                                    hashSet2.add("blockedByViewerStatus");
                                }
                                long j = c112345Ob.mResultSet.getLong(i, 19);
                                long j2 = c112345Ob.mResultSet.getLong(i, 20);
                                long j3 = c112345Ob.mResultSet.getLong(i, 21);
                                c2ldA00 = C2MH.A00(c112345Ob.mResultSet.getNullableInteger(i, 24));
                                if (c2ldA00 == null && (c2ldA00 = userA02.A0g) == null) {
                                    c2ldA00 = C2LD.A0L;
                                }
                                if (c2ldA00 != null) {
                                    if (!hashSet.contains("reachabilityStatusType")) {
                                        HashSet hashSet3 = new HashSet(hashSet);
                                        hashSet = hashSet3;
                                        hashSet3.add("reachabilityStatusType");
                                    }
                                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                    C35821gg c35821ggA00 = C35811gf.A00();
                                    c35821ggA00.A01(C6D9.A01, new C6D9(c112345Ob.mResultSet.getLong(i, 26)));
                                    AnonymousClass289 anonymousClass289 = C6DA.A01;
                                    Integer nullableInteger5 = c112345Ob.mResultSet.getNullableInteger(i, 53);
                                    if (nullableInteger5 == null) {
                                        c1cq = C1CQ.UNKNOWN;
                                        c35821ggA00.A01(anonymousClass289, new C6DA(c1cq));
                                        AnonymousClass289 anonymousClass2892 = C6DB.A01;
                                        nullableInteger = c112345Ob.mResultSet.getNullableInteger(i, 25);
                                        if (nullableInteger == null) {
                                            c6dc = C6DC.A01;
                                            c35821ggA00.A02(anonymousClass2892, new C6DB(c6dc));
                                            c35821ggA00.A02(C5TO.A0D, (c112345Ob.mResultSet.getString(i, 70) == null || c112345Ob.mResultSet.getString(i, 68) != null) ? new C5TO(AbstractC26579Cg4.A00(c112345Ob.mResultSet.getString(i, 75)), AbstractC33487FqQ.A00(c112345Ob.mResultSet.getString(i, 77)), c112345Ob.mResultSet.getNullableLong(i, 67), c112345Ob.mResultSet.getNullableLong(i, 66), c112345Ob.mResultSet.getNullableLong(i, 72), c112345Ob.mResultSet.getNullableLong(i, 73), null, c112345Ob.mResultSet.getString(i, 68), c112345Ob.mResultSet.getString(i, 69), c112345Ob.mResultSet.getString(i, 70), c112345Ob.mResultSet.getString(i, 71), false, c112345Ob.mResultSet.getBoolean(i, 79)) : null);
                                            c35821ggA00.A02(C6DD.A01, new C6DD(integer));
                                            AnonymousClass289 anonymousClass2893 = CommunityRoleParticipantMetadata.A01;
                                            CommunityRoleParticipantMetadata communityRoleParticipantMetadata = null;
                                            if (enumC182658ijA01 != null) {
                                                switch (enumC182658ijA01.ordinal()) {
                                                    case 0:
                                                    case 3:
                                                    case 5:
                                                    case 7:
                                                    case 8:
                                                        communityRoleParticipantMetadata = new CommunityRoleParticipantMetadata(enumC182658ijA01);
                                                        break;
                                                    case 1:
                                                    case 2:
                                                    case 4:
                                                    case 6:
                                                        break;
                                                    default:
                                                        throw C18N.A16();
                                                }
                                            }
                                            c35821ggA00.A02(anonymousClass2893, communityRoleParticipantMetadata);
                                            AnonymousClass289 anonymousClass2894 = C5TR.A01;
                                            string = c112345Ob.mResultSet.getString(i, 78);
                                            c5tr = null;
                                            if (string != null && !AbstractC18130li.A0Q(string)) {
                                                c5tr = new C5TR(string);
                                            }
                                            c35821ggA00.A02(anonymousClass2894, c5tr);
                                            HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
                                            if (!hashSet.contains("metadata")) {
                                                HashSet hashSet4 = new HashSet(hashSet);
                                                hashSet = hashSet4;
                                                hashSet4.add("metadata");
                                            }
                                            c5w0 = new C5W0(c2maA02, c2ldA00, userKey, capabilitiesA03, heterogeneousMapA00, num, str3, str2, strA04, string6, strA042, string3, hashSet, j3, j2, j);
                                            i3 = -801023452;
                                        } else {
                                            int iIntValue2 = nullableInteger.intValue();
                                            if (iIntValue2 == 0) {
                                                c6dc = C6DC.A0E;
                                            } else if (iIntValue2 == 1) {
                                                c6dc = C6DC.A02;
                                            } else if (iIntValue2 == 2) {
                                                c6dc = C6DC.A09;
                                            } else if (iIntValue2 == 3) {
                                                c6dc = C6DC.A0A;
                                            } else if (iIntValue2 == 4) {
                                                c6dc = C6DC.A0B;
                                            } else if (iIntValue2 == 5) {
                                                c6dc = C6DC.A05;
                                            } else if (iIntValue2 == 9) {
                                                c6dc = C6DC.A0D;
                                            } else if (iIntValue2 == 13) {
                                                c6dc = C6DC.A07;
                                            } else if (iIntValue2 == 17) {
                                                c6dc = C6DC.A03;
                                            } else if (iIntValue2 == 21) {
                                                c6dc = C6DC.A04;
                                            } else if (iIntValue2 == 25) {
                                                c6dc = C6DC.A0C;
                                            } else if (iIntValue2 == 29) {
                                                c6dc = C6DC.A06;
                                            } else if (iIntValue2 == 33) {
                                                c6dc = C6DC.A08;
                                            }
                                            c35821ggA00.A02(anonymousClass2892, new C6DB(c6dc));
                                            if (c112345Ob.mResultSet.getString(i, 70) == null) {
                                                c35821ggA00.A02(C5TO.A0D, (c112345Ob.mResultSet.getString(i, 70) == null || c112345Ob.mResultSet.getString(i, 68) != null) ? new C5TO(AbstractC26579Cg4.A00(c112345Ob.mResultSet.getString(i, 75)), AbstractC33487FqQ.A00(c112345Ob.mResultSet.getString(i, 77)), c112345Ob.mResultSet.getNullableLong(i, 67), c112345Ob.mResultSet.getNullableLong(i, 66), c112345Ob.mResultSet.getNullableLong(i, 72), c112345Ob.mResultSet.getNullableLong(i, 73), null, c112345Ob.mResultSet.getString(i, 68), c112345Ob.mResultSet.getString(i, 69), c112345Ob.mResultSet.getString(i, 70), c112345Ob.mResultSet.getString(i, 71), false, c112345Ob.mResultSet.getBoolean(i, 79)) : null);
                                                c35821ggA00.A02(C6DD.A01, new C6DD(integer));
                                                AnonymousClass289 anonymousClass28932 = CommunityRoleParticipantMetadata.A01;
                                                CommunityRoleParticipantMetadata communityRoleParticipantMetadata2 = null;
                                                if (enumC182658ijA01 != null) {
                                                }
                                                c35821ggA00.A02(anonymousClass28932, communityRoleParticipantMetadata2);
                                                AnonymousClass289 anonymousClass28942 = C5TR.A01;
                                                string = c112345Ob.mResultSet.getString(i, 78);
                                                c5tr = null;
                                                if (string != null) {
                                                    c5tr = new C5TR(string);
                                                }
                                                c35821ggA00.A02(anonymousClass28942, c5tr);
                                                HeterogeneousMap heterogeneousMapA002 = c35821ggA00.A00();
                                                if (!hashSet.contains("metadata")) {
                                                }
                                                c5w0 = new C5W0(c2maA02, c2ldA00, userKey, capabilitiesA03, heterogeneousMapA002, num, str3, str2, strA04, string6, strA042, string3, hashSet, j3, j2, j);
                                                i3 = -801023452;
                                            }
                                        }
                                    } else {
                                        int iIntValue3 = nullableInteger5.intValue();
                                        if (iIntValue3 == 0) {
                                            c1cq = C1CQ.CANNOT_REQUEST;
                                        } else if (iIntValue3 == 1) {
                                            c1cq = C1CQ.ARE_FRIENDS;
                                        } else if (iIntValue3 == 2) {
                                            c1cq = C1CQ.INCOMING_REQUEST;
                                        } else if (iIntValue3 == 3) {
                                            c1cq = C1CQ.OUTGOING_REQUEST;
                                        } else if (iIntValue3 == 4) {
                                            c1cq = C1CQ.CAN_REQUEST;
                                        }
                                        c35821ggA00.A01(anonymousClass289, new C6DA(c1cq));
                                        AnonymousClass289 anonymousClass28922 = C6DB.A01;
                                        nullableInteger = c112345Ob.mResultSet.getNullableInteger(i, 25);
                                        if (nullableInteger == null) {
                                        }
                                    }
                                } else {
                                    C2N6.A07(c2ldA00, "reachabilityStatusType");
                                }
                            } else {
                                int iIntValue4 = nullableInteger4.intValue();
                                if (iIntValue4 != 0) {
                                    if (iIntValue4 == 1) {
                                        num = C0RG.A01;
                                    } else if (iIntValue4 == 2) {
                                        num = C0RG.A0C;
                                    } else if (iIntValue4 == 3) {
                                        num = C0RG.A0N;
                                    } else if (iIntValue4 == 4) {
                                        num = C0RG.A0Y;
                                    } else if (iIntValue4 != 5) {
                                        if (iIntValue4 == 6) {
                                            num = C0RG.A0u;
                                        } else if (iIntValue4 == 7) {
                                            num = C0RG.A15;
                                        } else if (iIntValue4 == 8) {
                                            num = C0RG.A1G;
                                        } else if (iIntValue4 == 10) {
                                            num = C0RG.A1O;
                                        } else if (iIntValue4 == 11) {
                                            num = C0RG.A02;
                                        } else if (iIntValue4 == 12) {
                                            num = C0RG.A03;
                                        } else if (iIntValue4 == 13) {
                                            num = C0RG.A04;
                                        } else if (iIntValue4 == 14) {
                                            num = C0RG.A05;
                                        } else if (iIntValue4 == 15) {
                                            num = C0RG.A06;
                                        } else if (iIntValue4 == 16) {
                                            num = C0RG.A07;
                                        } else if (iIntValue4 == 17) {
                                            num = C0RG.A08;
                                        } else if (iIntValue4 == 18) {
                                            num = C0RG.A09;
                                        } else if (iIntValue4 == 19) {
                                            num = C0RG.A0A;
                                        } else if (iIntValue4 != 20) {
                                            if (iIntValue4 == 21) {
                                                num = C0RG.A0D;
                                            } else {
                                                if (iIntValue4 != 22) {
                                                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC93744aC.A0f(this.A00, 66216)).ACl("contactTypeExact is missing from contactType enum", 408167316);
                                                    interfaceC09250JqACl.A8a("contactTypeExact", iIntValue4);
                                                    interfaceC09250JqACl.report();
                                                }
                                            }
                                        }
                                    }
                                    if (c2maA02 == null) {
                                    }
                                    if (!hashSet.contains("blockedByViewerStatus")) {
                                    }
                                    long j4 = c112345Ob.mResultSet.getLong(i, 19);
                                    long j22 = c112345Ob.mResultSet.getLong(i, 20);
                                    long j32 = c112345Ob.mResultSet.getLong(i, 21);
                                    c2ldA00 = C2MH.A00(c112345Ob.mResultSet.getNullableInteger(i, 24));
                                    if (c2ldA00 == null) {
                                        c2ldA00 = C2LD.A0L;
                                    }
                                    if (c2ldA00 != null) {
                                    }
                                }
                                num = C0RG.A00;
                                if (c2maA02 == null) {
                                }
                                if (!hashSet.contains("blockedByViewerStatus")) {
                                }
                                long j42 = c112345Ob.mResultSet.getLong(i, 19);
                                long j222 = c112345Ob.mResultSet.getLong(i, 20);
                                long j322 = c112345Ob.mResultSet.getLong(i, 21);
                                c2ldA00 = C2MH.A00(c112345Ob.mResultSet.getNullableInteger(i, 24));
                                if (c2ldA00 == null) {
                                }
                                if (c2ldA00 != null) {
                                }
                            }
                        } else {
                            C2N6.A07(strA04, "authorName");
                        }
                        throw C0RU.createAndThrow();
                    }
                }
            }
            C02M.A00(i3);
            return c5w0;
        } catch (Throwable th) {
            C02M.A00(-1086234387);
            throw th;
        }
    }

    public final ImmutableList A08(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC21890AcA, 1);
        C02M.A05("ParticipantAdapterUtil.getOtherParticipants", -1884666310);
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            int count = ((C112345Ob) interfaceC21890AcA).mResultSet.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                if (!A05(interfaceC21890AcA, i2, i)) {
                    builder.add((Object) A07(interfaceC21890AcA, i2, i));
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0C(immutableListBuild);
            C02M.A00(1607146468);
            return immutableListBuild;
        } catch (Throwable th) {
            C02M.A00(483067633);
            throw th;
        }
    }

    public final Integer A09(InterfaceC21890AcA interfaceC21890AcA, int i) {
        Object next;
        C02M.A05("ParticipantAdapterUtil.getThreadViewerIndex", 1121579272);
        try {
            Iterator it = AbstractC066207a.A09(0, C18N.A04((C112345Ob) interfaceC21890AcA)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (A05(interfaceC21890AcA, AnonymousClass001.A01(next), i)) {
                    break;
                }
            }
            Integer num = (Integer) next;
            C02M.A00(-1778968553);
            return num;
        } catch (Throwable th) {
            C02M.A00(1579201727);
            throw th;
        }
    }

    @NeverInline
    public final String A0A(InterfaceC21890AcA interfaceC21890AcA, int i, int i2) {
        C02M.A05("ParticipantAdapterUtil.getParticipantDisplayName", -2131807980);
        try {
            String strA04 = A04(interfaceC21890AcA, null, i, i2);
            C02M.A00(-542649228);
            return strA04;
        } catch (Throwable th) {
            C02M.A00(-2124557539);
            throw th;
        }
    }

    public final boolean A0B(InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, int i, int i2, int i3) {
        boolean zA05;
        C24750yX.A0G(interfaceC161537hH, 2);
        C02M.A05("ParticipantAdapterUtil.isSelfContact", -608644656);
        try {
            if (i == -1) {
                zA05 = false;
                if (i2 != -1) {
                    zA05 = ((C112355Oc) interfaceC161537hH).mResultSet.getBoolean(i2, 4);
                }
                C02M.A00(-384784064);
                return zA05;
            }
            zA05 = A05(interfaceC21890AcA, i, i3);
            C02M.A00(-384784064);
            return zA05;
        } catch (Throwable th) {
            C02M.A00(-1429109426);
            throw th;
        }
    }
}
