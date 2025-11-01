package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U44 extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ C42271tO $badgeInfo;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ InterfaceC30154EAo $friendRequestEventListeners;
    public final /* synthetic */ C0WF $friendRequestsUiState;
    public final /* synthetic */ boolean $isPrimaryButtonToRightEnabled;
    public final /* synthetic */ Function0 $onBackClick;
    public final /* synthetic */ Function0 $onLongClick;
    public final /* synthetic */ InterfaceC30164EAy $pymkSectionEventListeners;
    public final /* synthetic */ C0WF $pymkSuggestionsUiState;
    public final /* synthetic */ boolean $useCustomTitleBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U44(C42271tO c42271tO, InterfaceC30154EAo interfaceC30154EAo, InterfaceC30164EAy interfaceC30164EAy, MigColorScheme migColorScheme, Function0 function0, Function0 function02, C0WF c0wf, C0WF c0wf2, int i, boolean z, boolean z2) {
        super(2);
        this.$friendRequestsUiState = c0wf;
        this.$pymkSuggestionsUiState = c0wf2;
        this.$onBackClick = function0;
        this.$friendRequestEventListeners = interfaceC30154EAo;
        this.$pymkSectionEventListeners = interfaceC30164EAy;
        this.$useCustomTitleBar = z;
        this.$colorScheme = migColorScheme;
        this.$badgeInfo = c42271tO;
        this.$isPrimaryButtonToRightEnabled = z2;
        this.$onLongClick = function02;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C0WF c0wf = this.$friendRequestsUiState;
        C0WF c0wf2 = this.$pymkSuggestionsUiState;
        Function0 function0 = this.$onBackClick;
        InterfaceC30154EAo interfaceC30154EAo = this.$friendRequestEventListeners;
        InterfaceC30164EAy interfaceC30164EAy = this.$pymkSectionEventListeners;
        boolean z = this.$useCustomTitleBar;
        MigColorScheme migColorScheme = this.$colorScheme;
        SpV.A00(interfaceC10960SgA0R, this.$badgeInfo, interfaceC30154EAo, interfaceC30164EAy, migColorScheme, function0, this.$onLongClick, c0wf, c0wf2, AbstractC58458THb.A00(this.$$changed), z, this.$isPrimaryButtonToRightEnabled);
        return C0Es.A00;
    }
}
