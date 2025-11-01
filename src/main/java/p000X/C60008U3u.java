package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3u */
/* loaded from: classes11.dex */
public final class C60008U3u extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ InterfaceC60065U6a $accessory;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Function0 $onClick;
    public final /* synthetic */ InterfaceC60066U6b $profile;
    public final /* synthetic */ String $subtitle;
    public final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60008U3u(UCC ucc, InterfaceC60065U6a interfaceC60065U6a, InterfaceC60066U6b interfaceC60066U6b, String str, String str2, Function0 function0, int i, int i2, boolean z) {
        super(2);
        this.$profile = interfaceC60066U6b;
        this.$title = str;
        this.$modifier = ucc;
        this.$subtitle = str2;
        this.$accessory = interfaceC60065U6a;
        this.$enabled = z;
        this.$onClick = function0;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        InterfaceC60066U6b interfaceC60066U6b = this.$profile;
        String str = this.$title;
        UCC ucc = this.$modifier;
        String str2 = this.$subtitle;
        TNl.A00(interfaceC10960SgA0R, ucc, this.$accessory, interfaceC60066U6b, str, str2, this.$onClick, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$enabled);
        return C0Es.A00;
    }
}
