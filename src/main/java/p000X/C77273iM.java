package p000X;

import com.facebook.analytics2.healthcounter.HCLogDataStruct;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77273iM implements InterfaceC76123eX {
    public static C77273iM A00;
    public static C77333iS A01;
    public static C1OR A02;
    public static HandlerC77323iR A03;
    public static InterfaceC93304Yq A04;
    public static boolean A05;
    public static boolean A06;
    public static final C77283iN A07 = new C77283iN();

    @Override // p000X.InterfaceC76123eX
    public void Bez(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(str3, 2);
        Bf1(str, str2, str3, null);
    }

    @Override // p000X.InterfaceC76123eX
    public void Bf1(String str, String str2, String str3, Function0 function0) {
        String str4;
        String str5;
        C24750yX.A0G(str, 0);
        if (A01 == null) {
            str5 = "clientSamplingHandler";
        } else {
            if (function0 == null || !(A06 || A05)) {
                str4 = "";
            } else {
                try {
                    str4 = (String) function0.invoke();
                    if (str4 == null) {
                        str4 = "{error: \"Failed to execute payload callback\"}";
                    }
                } catch (Exception e) {
                    C18960nH.A0H("Analytics2HealthCounterLogger", "Failed to execute payload callback", e);
                    str4 = "{error: \"Failed to parse debug data payload\"}";
                }
            }
            HandlerC77323iR handlerC77323iR = A03;
            if (handlerC77323iR != null) {
                handlerC77323iR.sendMessage(handlerC77323iR.obtainMessage(handlerC77323iR.A00, new HCLogDataStruct(0L, str, 1L, str2, str3, str4)));
                return;
            }
            str5 = "hcLogQueue";
        }
        C24750yX.A0O(str5);
        throw C0RU.createAndThrow();
    }
}
