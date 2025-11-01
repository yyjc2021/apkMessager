package p000X;

import android.os.BaseBundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4D extends C0RQ implements Function2 {
    public final /* synthetic */ String $acceptKey;
    public final /* synthetic */ Function0 $addMentionsCallback;
    public final /* synthetic */ Fragment $fragment;
    public final /* synthetic */ Function0 $onDismissCallback;
    public final /* synthetic */ String $requestKey;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C143036mS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4D(Fragment fragment, C143036mS c143036mS, ThreadKey threadKey, String str, String str2, Function0 function0, Function0 function02) {
        super(2);
        this.$acceptKey = str;
        this.this$0 = c143036mS;
        this.$threadKey = threadKey;
        this.$addMentionsCallback = function0;
        this.$onDismissCallback = function02;
        this.$fragment = fragment;
        this.$requestKey = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 function0;
        C2M9 c2m9;
        int iOrdinal;
        BaseBundle baseBundle = (BaseBundle) obj2;
        C24750yX.A0G(baseBundle, 1);
        if (baseBundle.getBoolean(this.$acceptKey)) {
            C45401z8 c45401z8A04 = C143036mS.A04(this.this$0);
            ThreadKey threadKey = this.$threadKey;
            AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A04), C45401z8.A05(c45401z8A04), C18M.A00((threadKey == null || (c2m9 = threadKey.A06) == null || !((iOrdinal = c2m9.ordinal()) == 16 || iOrdinal == 17 || iOrdinal == 20)) ? 315 : 475), true);
            function0 = this.$addMentionsCallback;
        } else {
            function0 = this.$onDismissCallback;
        }
        function0.invoke();
        AbstractC12000Wq.A00(this.$fragment, this.$requestKey);
        return C0Es.A00;
    }
}
