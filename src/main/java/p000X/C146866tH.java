package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146866tH extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $logThreadFbIdFromMetadata;
    public final /* synthetic */ C273418w $lssEventTracker$delegate;
    public final /* synthetic */ C140636i0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C146866tH(C273418w c273418w, C140636i0 c140636i0, boolean z) {
        super(1);
        this.this$0 = c140636i0;
        this.$logThreadFbIdFromMetadata = z;
        this.$lssEventTracker$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C146876tI c146876tI = (C146876tI) obj;
        InterfaceC36410HRk interfaceC36410HRkA0X = this.this$0.A0X();
        Object obj2 = interfaceC36410HRkA0X;
        if (interfaceC36410HRkA0X != null) {
            c146876tI.A02 = interfaceC36410HRkA0X;
            C140636i0 c140636i0 = this.this$0;
            c146876tI.A04 = ((AbstractC22421AlL) c140636i0).A0a.A06.toString();
            c146876tI.A00 = (C141056il) c140636i0.A0D.A00.get();
            c146876tI.A01 = (C146886tJ) this.$lssEventTracker$delegate.A00.get();
            boolean zAc4 = ((MobileConfigUnsafeContext) this.this$0.A0Q()).Ac4(36323990121370715L);
            Object objValueOf = Boolean.valueOf(zAc4);
            obj2 = objValueOf;
            if (objValueOf != null) {
                c146876tI.A06 = zAc4;
                boolean zAc42 = ((MobileConfigUnsafeContext) this.this$0.A0Q()).Ac4(36323990121239641L);
                Object objValueOf2 = Boolean.valueOf(zAc42);
                obj2 = objValueOf2;
                if (objValueOf2 != null) {
                    c146876tI.A05 = zAc42;
                    boolean zAc43 = ((MobileConfigUnsafeContext) this.this$0.A0Q()).Ac4(36318196210808371L);
                    Object objValueOf3 = Boolean.valueOf(zAc43);
                    obj2 = objValueOf3;
                    if (objValueOf3 != null) {
                        c146876tI.A07 = zAc43;
                        boolean z = this.$logThreadFbIdFromMetadata;
                        Object objValueOf4 = Boolean.valueOf(z);
                        obj2 = objValueOf4;
                        if (objValueOf4 != null) {
                            c146876tI.A08 = z;
                            C140636i0 c140636i02 = this.this$0;
                            ThreadKey threadKey = ((AbstractC22421AlL) c140636i02).A0a;
                            long j = 0;
                            if (threadKey.A11()) {
                                if (!z) {
                                    j = GRJ.A00(c140636i02.A02, c140636i02.A07, threadKey).A00;
                                }
                            } else if (threadKey.A1L()) {
                                j = threadKey.A04;
                            }
                            c146876tI.A03 = Long.valueOf(j);
                            return new C146896tK(c146876tI);
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(obj2);
        throw C0RU.createAndThrow();
    }
}
