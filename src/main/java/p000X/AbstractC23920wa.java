package p000X;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Set;

/* renamed from: X.0wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23920wa {
    public static AbstractC23920wa A0D;
    public int A00;
    public boolean A01;
    public final C0XP A02;
    public final C0XP A03;
    public final AnonymousClass178 A04;
    public final AnonymousClass178 A05;
    public final AnonymousClass178 A06;
    public final InterfaceC16420iF A07;
    public volatile Boolean A08;
    public volatile String A09;
    public volatile String A0A;
    public volatile String A0B;
    public volatile String A0C;

    public /* synthetic */ AbstractC23920wa(InterfaceC16420iF interfaceC16420iF) {
        C08640Gh c08640Gh = new C08640Gh();
        C08650Gi c08650Gi = new C08650Gi();
        C08650Gi c08650Gi2 = new C08650Gi();
        C24750yX.A0G(interfaceC16420iF, 1);
        this.A07 = interfaceC16420iF;
        this.A04 = c08640Gh;
        this.A06 = c08650Gi;
        this.A05 = c08650Gi2;
        this.A00 = 1;
        this.A02 = new C0XP(1);
        this.A03 = new C0XP(2);
    }

    public static final String A00(Intent intent, HashMap map) {
        int flags;
        if (intent == null || (flags = intent.getFlags()) == 0) {
            return "NO_FLAGS";
        }
        LinkedList linkedList = new LinkedList();
        for (Object obj : map.keySet()) {
            C24750yX.A0C(obj);
            int iIntValue = ((Number) obj).intValue();
            if ((iIntValue & flags) != 0) {
                linkedList.add(map.get(Integer.valueOf(iIntValue)));
            }
        }
        if (linkedList.isEmpty()) {
            return "Unknown flags: ${Integer.toBinaryString(flagsOnIncomingIntent)}";
        }
        String strJoin = TextUtils.join(" | ", linkedList);
        if (strJoin != null) {
            return strJoin;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static void A01(Intent intent, AbstractC23920wa abstractC23920wa) {
        if (intent != null) {
            ComponentName component = intent.getComponent();
            String action = intent.getAction();
            Set<String> categories = intent.getCategories();
            Uri data = intent.getData();
            String scheme = data != null ? data.getScheme() : null;
            if (component != null) {
                InterfaceC16420iF interfaceC16420iF = abstractC23920wa.A07;
                String shortClassName = component.getShortClassName();
                C24750yX.A0C(shortClassName);
                interfaceC16420iF.Bia("intentComponent", shortClassName);
            }
            if (action != null) {
                abstractC23920wa.A07.Bia("intentAction", action);
            }
            if (categories != null) {
                abstractC23920wa.A07.Bia("intentCategories", categories.toString());
            }
            if (scheme != null) {
                abstractC23920wa.A07.Bia("intentUriScheme", scheme);
            }
        }
    }

    public static final void A02(Intent intent, AbstractC23920wa abstractC23920wa, Integer num, String str) {
        String str2;
        String action;
        String str3;
        C0XP c0xp;
        String strA00;
        AbstractC20710qO abstractC20710qO;
        EnumC20320pd enumC20320pd;
        boolean z;
        int flags;
        String action2;
        if (!abstractC23920wa.A01) {
            abstractC23920wa.A01 = true;
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 0:
                    str3 = "Activity";
                    break;
                case 1:
                    str3 = "Service";
                    break;
                default:
                    str3 = "Receiver";
                    break;
            }
            String strA04 = C24750yX.A04(str3);
            abstractC23920wa.A0A = strA04;
            abstractC23920wa.A09 = str;
            C08660Gj.A01.A00 = str;
            abstractC23920wa.A0B = intent != null ? intent.getAction() : null;
            InterfaceC16420iF interfaceC16420iF = abstractC23920wa.A07;
            interfaceC16420iF.Bia("firstComponent", strA04);
            interfaceC16420iF.Bia("firstComponentName", str);
            if (iIntValue == 0) {
                c0xp = abstractC23920wa.A02;
            } else if (iIntValue != 2) {
                strA00 = StrictModeDI.empty;
                interfaceC16420iF.Bia("firstIntentFlags", strA00);
                abstractC20710qO = C20800qY.A00;
                ReportFieldString reportFieldString = AbstractC19630oQ.A5U;
                enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                abstractC20710qO.A02(reportFieldString, enumC20320pd, strA04);
                abstractC20710qO.A02(AbstractC19630oQ.A5T, enumC20320pd, str);
                if (intent != null && (action2 = intent.getAction()) != null) {
                    abstractC20710qO.A02(AbstractC19630oQ.A6Y, enumC20320pd, action2);
                }
                z = false;
                if (intent != null && (flags = intent.getFlags()) != 0 && (2097152 & flags) != 0) {
                    z = true;
                }
                abstractC23920wa.A08 = Boolean.valueOf(z);
            } else {
                c0xp = abstractC23920wa.A03;
            }
            strA00 = A00(intent, c0xp);
            interfaceC16420iF.Bia("firstIntentFlags", strA00);
            abstractC20710qO = C20800qY.A00;
            ReportFieldString reportFieldString2 = AbstractC19630oQ.A5U;
            enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
            abstractC20710qO.A02(reportFieldString2, enumC20320pd, strA04);
            abstractC20710qO.A02(AbstractC19630oQ.A5T, enumC20320pd, str);
            if (intent != null) {
                abstractC20710qO.A02(AbstractC19630oQ.A6Y, enumC20320pd, action2);
            }
            z = false;
            if (intent != null) {
                z = true;
            }
            abstractC23920wa.A08 = Boolean.valueOf(z);
        }
        switch (num.intValue()) {
            case 0:
                str2 = "Activity";
                break;
            case 1:
                str2 = "Service";
                break;
            default:
                str2 = "Receiver";
                break;
        }
        String strA042 = C24750yX.A04(str2);
        AbstractC20710qO abstractC20710qO2 = C20800qY.A00;
        ReportFieldString reportFieldString3 = AbstractC19630oQ.A5d;
        EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
        abstractC20710qO2.A02(reportFieldString3, enumC20320pd2, strA042);
        abstractC20710qO2.A02(AbstractC19630oQ.A5c, enumC20320pd2, str);
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        abstractC20710qO2.A02(AbstractC19630oQ.A5e, enumC20320pd2, action);
    }

    public void A03(Intent intent) {
        A01(intent, this);
        this.A07.Bia("intentFlags", A00(intent, this.A02));
    }
}
