package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3p */
/* loaded from: classes11.dex */
public final class C60003U3p extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ C42271tO $badgeInfo;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ EnumC34131dQ $migIconName;
    public final /* synthetic */ Function0 $onBackClick;
    public final /* synthetic */ Function0 $onLongClick;
    public final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60003U3p(EnumC34131dQ enumC34131dQ, C42271tO c42271tO, MigColorScheme migColorScheme, String str, Function0 function0, Function0 function02, int i, int i2) {
        super(2);
        this.$badgeInfo = c42271tO;
        this.$title = str;
        this.$onBackClick = function0;
        this.$colorScheme = migColorScheme;
        this.$migIconName = enumC34131dQ;
        this.$onLongClick = function02;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C42271tO c42271tO = this.$badgeInfo;
        String str = this.$title;
        Function0 function0 = this.$onBackClick;
        SpU.A00(interfaceC10960SgA0R, this.$migIconName, c42271tO, this.$colorScheme, str, function0, this.$onLongClick, AbstractC58458THb.A00(this.$$changed), this.$$default);
        return C0Es.A00;
    }
}
