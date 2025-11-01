package p000X;

import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapBucketMapper;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.quicksnap.repository.MsgrQuicksnapBucketMapper", m489f = "MsgrQuicksnapBucketMapper.kt", i = {0, 0}, m490l = {82}, m491m = "mapToMsgrQuicksnapBuckets", n = {"quicksnapBuckets", "msgrQuicksnapThreadkeyRepository"}, s = {"L$0", "L$1"})
/* renamed from: X.Dkj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28993Dkj extends C0M7 {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsgrQuicksnapBucketMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28993Dkj(MsgrQuicksnapBucketMapper msgrQuicksnapBucketMapper, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = msgrQuicksnapBucketMapper;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(null, null, this);
    }
}
