package p000X;

import androidx.savedstate.serialization.serializers.SparseArraySerializer$SparseArraySurrogate$Companion;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import java.util.List;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;

@Serializable
/* renamed from: X.Mru */
/* loaded from: classes9.dex */
public final class C48003Mru {
    public static final SerialDescriptor A02;
    public List A00;
    public List A01;
    public static final SparseArraySerializer$SparseArraySurrogate$Companion Companion = new SparseArraySerializer$SparseArraySurrogate$Companion();
    public static final C0K4[] A03 = {AnonymousClass016.A00(C0RG.A01, new C51055OjH(2)), null};

    static {
        C2WO c2woA0p = ECJ.A0p("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", null, 2);
        c2woA0p.A02(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE, false);
        c2woA0p.A02("values", false);
        A02 = c2woA0p;
    }
}
