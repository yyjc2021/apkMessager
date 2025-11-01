package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2SK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2SK extends C0RQ implements Function1 {
    public static final C2SK A00 = new C2SK();

    public C2SK() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA0V;
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        StaticUnitConfig staticUnitConfig = C2SH.A0D;
        int iIntValue = ((Number) entry.getKey()).intValue();
        switch (iIntValue) {
            case 0:
                strA0V = "ACTIVE_NOW";
                break;
            case 1:
                strA0V = "MONTAGE_COMPOSE";
                break;
            case 2:
                strA0V = "MY_MONTAGE";
                break;
            case 3:
                strA0V = "MONTAGE";
                break;
            case 4:
                strA0V = "NUX";
                break;
            case 5:
                strA0V = "LOAD_MORE";
                break;
            case 6:
                strA0V = "CLOSE_CONNECTION";
                break;
            case 7:
                strA0V = "PLACEHOLDER";
                break;
            case 8:
                strA0V = "STATUS_COMPOSE";
                break;
            case 9:
                strA0V = "NOTES";
                break;
            case 10:
                strA0V = "MEMORIES";
                break;
            case 11:
                strA0V = "MSPLIT_CONTACT";
                break;
            case 12:
                strA0V = "BIRTHDAY_SPARK";
                break;
            case 13:
                strA0V = "UNREAD_REELS";
                break;
            case 14:
                strA0V = "NOTE_PROMPT";
                break;
            case 15:
                strA0V = "COMBINED_ONLINE_NOW";
                break;
            case 16:
                strA0V = "COMBINED_SEE_MORE";
                break;
            default:
                strA0V = AbstractC10760Rg.A0V("UNKNOWN_TYPE_", iIntValue);
                break;
        }
        return AbstractC10760Rg.A0h(strA0V, " = ", ((Number) entry.getValue()).intValue());
    }
}
