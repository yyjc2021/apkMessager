package p000X;

import com.facebook.msys.mca.MailboxCallback;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TgO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58991TgO implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Function1 A01;

    @NeverInline
    public C58991TgO(long j, Function1 function1) {
        this.A01 = function1;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        TDZ tdz = (TDZ) obj;
        Function1 function1 = this.A01;
        String str = tdz.A03;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = tdz.A05;
        if (str3 == null) {
            str3 = "";
        }
        Number number = tdz.A01;
        if (number != null && (string = number.toString()) != null) {
            str2 = string;
        }
        String str4 = tdz.A02;
        List listA0w = (str4 == null || str4.length() == 0) ? C17700kr.A00 : C18O.A0w(str4, "\u001f", 0);
        String str5 = tdz.A04;
        List listA0w2 = (str5 == null || str5.length() == 0) ? C17700kr.A00 : C18O.A0w(str5, "\u001f", 0);
        Boolean bool = tdz.A00;
        function1.invoke(new C23959BSw(str, str3, str2, String.valueOf(this.A00), listA0w, listA0w2, bool != null ? bool.booleanValue() : false));
    }
}
