package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.caa.shared.passkey.PasskeyService;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.EKp */
/* loaded from: classes7.dex */
public final class C30382EKp extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1679$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30382EKp(Object obj, Object obj2, Object obj3, String str, int i, boolean z) {
        super(1);
        this.f1679$t = i;
        this.A02 = obj;
        this.A00 = obj2;
        this.A03 = str;
        this.A04 = z;
        this.A01 = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f1679$t) {
            case 0:
                throw AnonymousClass001.A0R("setName");
            case 1:
                AbstractC22352AkD.A1V(this.A01, ((PasskeyService) this.A02).A07((Context) this.A00, this.A03, (String) obj, this.A04));
                break;
            case 2:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                EH2 eh2 = (EH2) this.A02;
                String str = this.A03;
                EH2.A03((FbUserSession) this.A00, (EnumC30319EIa) this.A01, eh2, immutableList, str, this.A04);
                break;
            default:
                Function3 function3 = (Function3) obj;
                C24750yX.A0G(function3, 0);
                String str2 = this.A03;
                List list = (List) this.A00;
                return new C36555HYi((C80003nb) this.A01, (AnonymousClass473) this.A02, str2, list, function3, this.A04);
        }
        return C0Es.A00;
    }
}
