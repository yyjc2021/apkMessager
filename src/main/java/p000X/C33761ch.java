package p000X;

import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.MainActivityRecreate;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1ch */
/* loaded from: classes2.dex */
public final class C33761ch implements InterfaceC30531Og {
    public Integer A00;
    public final InterfaceC19400o0 A02 = new C62342s4(this, 2);
    public final C273418w A01 = C273518x.A00(67767);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x018b A[LOOP:0: B:229:0x0185->B:231:0x018b, LOOP_END] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        String str2;
        String str3;
        String strA00;
        String strA002;
        boolean zEquals;
        Integer num;
        boolean zEquals2;
        String str4;
        String str5;
        String str6;
        boolean zEquals3;
        ReentrantLock reentrantLock;
        Iterator it;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1978666013:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate")) {
                    BeforeActivityCreate beforeActivityCreate = (BeforeActivityCreate) interfaceC872644c;
                    C24750yX.A0G(beforeActivityCreate, 0);
                    if (this.A00 == null) {
                        str2 = beforeActivityCreate.A02;
                        str3 = beforeActivityCreate.A05;
                        switch (str2.hashCode()) {
                            case -2130150370:
                                strA00 = "ThreadViewActivity";
                                zEquals3 = str2.equals(strA00);
                                if (!zEquals3) {
                                    num = C0RG.A1O;
                                    break;
                                } else {
                                    num = C0RG.A01;
                                    break;
                                }
                            case -1884147342:
                                if (str2.equals("InCallActivity")) {
                                    num = C0RG.A0C;
                                    break;
                                }
                                break;
                            case -1809062296:
                                zEquals2 = str2.equals("SwitchAccountActivity");
                                if (!zEquals2) {
                                    num = C0RG.A0u;
                                    break;
                                }
                                break;
                            case -1781017177:
                                strA00 = "ThreadViewBubblesActivity";
                                zEquals3 = str2.equals(strA00);
                                if (!zEquals3) {
                                }
                                break;
                            case -1760956529:
                                if (str2.equals("ShareIntentHandler")) {
                                    num = C0RG.A0N;
                                    break;
                                }
                                break;
                            case -1496762650:
                                str4 = "SecureIntentHandlerActivity";
                                if (str2.equals(str4) && str3 != null) {
                                    switch (str3.hashCode()) {
                                        case -2137146394:
                                            str5 = "accounts";
                                            zEquals2 = str3.equals(str5);
                                            if (!zEquals2) {
                                            }
                                            break;
                                        case -2004813920:
                                            str6 = "groupthreadfbid";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case -1756756484:
                                            str6 = "advanced_crypto_one_to_one";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case -1605565160:
                                            str6 = "group-thread";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case -1558003124:
                                            str6 = "user-thread";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case -1337936983:
                                            zEquals = str3.equals("threads");
                                            if (!zEquals) {
                                                num = C0RG.A00;
                                                break;
                                            }
                                            break;
                                        case -1036026319:
                                            str6 = "social_channel";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case -465518978:
                                            str6 = "advanced_crypto_group";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case 3599307:
                                            str6 = "user";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case 35421227:
                                            str5 = "app_redirect_account_switch";
                                            zEquals2 = str3.equals(str5);
                                            if (!zEquals2) {
                                            }
                                            break;
                                        case 300911179:
                                            str6 = "marketplace";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case 323795845:
                                            str6 = "broadcast_channel";
                                            zEquals3 = str3.equals(str6);
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case 571815286:
                                            str5 = "notification_to_account_switch";
                                            zEquals2 = str3.equals(str5);
                                            if (!zEquals2) {
                                            }
                                            break;
                                    }
                                }
                                num = C0RG.A1O;
                                break;
                            case -1358130641:
                                strA00 = ECE.A00(385);
                                zEquals3 = str2.equals(strA00);
                                if (!zEquals3) {
                                }
                                break;
                            case -293205475:
                                str4 = "IntentHandlerActivity";
                                if (str2.equals(str4)) {
                                    switch (str3.hashCode()) {
                                        case -2137146394:
                                            break;
                                        case -2004813920:
                                            break;
                                        case -1756756484:
                                            break;
                                        case -1605565160:
                                            break;
                                        case -1558003124:
                                            break;
                                        case -1337936983:
                                            break;
                                        case -1036026319:
                                            break;
                                        case -465518978:
                                            break;
                                        case 3599307:
                                            break;
                                        case 35421227:
                                            break;
                                        case 300911179:
                                            break;
                                        case 323795845:
                                            break;
                                        case 571815286:
                                            break;
                                    }
                                }
                                num = C0RG.A1O;
                                break;
                            case -115582837:
                                strA002 = AbstractC44809L6o.A00(185);
                                if (!str2.equals(strA002)) {
                                    num = C0RG.A15;
                                    break;
                                }
                                break;
                            case 1136912392:
                                zEquals = str2.equals("MainActivity");
                                if (!zEquals) {
                                }
                                break;
                            case 1212291662:
                                strA002 = "LaunchScreenActivity";
                                if (!str2.equals(strA002)) {
                                }
                                break;
                            case 2130715518:
                                strA00 = "MsysThreadViewActivity";
                                zEquals3 = str2.equals(strA00);
                                if (!zEquals3) {
                                }
                                break;
                        }
                        this.A00 = num;
                        C1SK c1sk = (C1SK) this.A01.A00.get();
                        reentrantLock = c1sk.A02;
                        reentrantLock.lock();
                        try {
                            c1sk.A00 = num;
                            reentrantLock.unlock();
                            it = c1sk.A01.iterator();
                            while (it.hasNext()) {
                                ((C49m) it.next()).C02(num);
                            }
                            BackgroundStartupDetector.Companion.A06(this.A02);
                            return;
                        } catch (Throwable th) {
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -1519951078:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart")) {
                    ActivityStart activityStart = (ActivityStart) interfaceC872644c;
                    C24750yX.A0G(activityStart, 0);
                    if (this.A00 == null) {
                        str2 = activityStart.A02;
                        str3 = activityStart.A05;
                        switch (str2.hashCode()) {
                            case -2130150370:
                                break;
                            case -1884147342:
                                break;
                            case -1809062296:
                                break;
                            case -1781017177:
                                break;
                            case -1760956529:
                                break;
                            case -1496762650:
                                break;
                            case -1358130641:
                                break;
                            case -293205475:
                                break;
                            case -115582837:
                                break;
                            case 1136912392:
                                break;
                            case 1212291662:
                                break;
                            case 2130715518:
                                break;
                        }
                        this.A00 = num;
                        C1SK c1sk2 = (C1SK) this.A01.A00.get();
                        reentrantLock = c1sk2.A02;
                        reentrantLock.lock();
                        c1sk2.A00 = num;
                        reentrantLock.unlock();
                        it = c1sk2.A01.iterator();
                        while (it.hasNext()) {
                        }
                        BackgroundStartupDetector.Companion.A06(this.A02);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case -1378662768:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.appstart.events.MainActivityRecreate")) {
                    MainActivityRecreate mainActivityRecreate = (MainActivityRecreate) interfaceC872644c;
                    C24750yX.A0G(mainActivityRecreate, 0);
                    if (this.A00 == null) {
                        if (!mainActivityRecreate.A02 && !mainActivityRecreate.A01) {
                            if (mainActivityRecreate.A00) {
                                num = C0RG.A0Y;
                            } else if (!mainActivityRecreate.A03) {
                                return;
                            } else {
                                num = C0RG.A0j;
                            }
                        }
                        this.A00 = num;
                        C1SK c1sk22 = (C1SK) this.A01.A00.get();
                        reentrantLock = c1sk22.A02;
                        reentrantLock.lock();
                        c1sk22.A00 = num;
                        reentrantLock.unlock();
                        it = c1sk22.A01.iterator();
                        while (it.hasNext()) {
                        }
                        BackgroundStartupDetector.Companion.A06(this.A02);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 704196993:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible")) {
                    FragmentVisible fragmentVisible = (FragmentVisible) interfaceC872644c;
                    C24750yX.A0G(fragmentVisible, 0);
                    if (this.A00 == null) {
                        str3 = fragmentVisible.A00;
                        if (!C24750yX.areEqual(str3, "")) {
                            switch (str3.hashCode()) {
                                case -1654463173:
                                    str6 = "msys_thread_view";
                                    zEquals3 = str3.equals(str6);
                                    if (!zEquals3) {
                                    }
                                    break;
                                case 100344454:
                                    if (str3.equals("inbox")) {
                                    }
                                    break;
                                case 357304895:
                                    if (str3.equals("highlights")) {
                                        num = C0RG.A1G;
                                        break;
                                    }
                                    break;
                                case 1931090874:
                                    str6 = "thread_view";
                                    zEquals3 = str3.equals(str6);
                                    if (!zEquals3) {
                                    }
                                    break;
                            }
                        }
                        this.A00 = num;
                        C1SK c1sk222 = (C1SK) this.A01.A00.get();
                        reentrantLock = c1sk222.A02;
                        reentrantLock.lock();
                        c1sk222.A00 = num;
                        reentrantLock.unlock();
                        it = c1sk222.A01.iterator();
                        while (it.hasNext()) {
                        }
                        BackgroundStartupDetector.Companion.A06(this.A02);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1910663505:
                if (str.equals("com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentVisible")) {
                    if (this.A00 != null) {
                        return;
                    }
                    num = C0RG.A1O;
                    this.A00 = num;
                    C1SK c1sk2222 = (C1SK) this.A01.A00.get();
                    reentrantLock = c1sk2222.A02;
                    reentrantLock.lock();
                    c1sk2222.A00 = num;
                    reentrantLock.unlock();
                    it = c1sk2222.A01.iterator();
                    while (it.hasNext()) {
                    }
                    BackgroundStartupDetector.Companion.A06(this.A02);
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
