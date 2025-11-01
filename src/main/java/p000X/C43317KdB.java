package p000X;

import android.content.Context;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "libraries.access.src.main.base.interfaces.defaultimpl.DefaultFxUnifiedAccessLibraryReader$readAuthDataForSingleRequestWithCoroutine$1", m489f = "DefaultFxUnifiedAccessLibraryReader.kt", i = {}, m490l = {122}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.KdB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43317KdB extends C0NU implements Function2 {
    public final /* synthetic */ C118825ig $bloksContext;
    public final /* synthetic */ String $callerClass;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ AbstractC63382tr $dispatcher;
    public final /* synthetic */ String $featureName;
    public final /* synthetic */ C1082256e $fxAccountRequestItem;
    public final /* synthetic */ AnonymousClass473 $session;
    public final /* synthetic */ String $waterfallId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43317KdB(Context context, C118825ig c118825ig, AnonymousClass473 anonymousClass473, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, AbstractC63382tr abstractC63382tr, C1082256e c1082256e) {
        super(2, interfaceC09350Kg);
        this.$context = context;
        this.$fxAccountRequestItem = c1082256e;
        this.$featureName = str;
        this.$session = anonymousClass473;
        this.$bloksContext = c118825ig;
        this.$callerClass = str2;
        this.$dispatcher = abstractC63382tr;
        this.$waterfallId = str3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Context context = this.$context;
        C1082256e c1082256e = this.$fxAccountRequestItem;
        String str = this.$featureName;
        AnonymousClass473 anonymousClass473 = this.$session;
        return new C43317KdB(context, this.$bloksContext, anonymousClass473, str, this.$callerClass, this.$waterfallId, interfaceC09350Kg, this.$dispatcher, c1082256e);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43317KdB) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C44065Kq5 c44065Kq5 = C44065Kq5.A00;
        Context context = this.$context;
        C1082256e c1082256e = this.$fxAccountRequestItem;
        String str = this.$featureName;
        AnonymousClass473 anonymousClass473 = this.$session;
        C118825ig c118825ig = this.$bloksContext;
        AbstractC63382tr abstractC63382tr = this.$dispatcher;
        String str2 = this.$waterfallId;
        this.label = 1;
        Object objA04 = C44065Kq5.A04(context, c118825ig, anonymousClass473, str, str2, this, abstractC63382tr, c1082256e, c44065Kq5);
        return objA04 == c0ay ? c0ay : objA04;
    }
}
