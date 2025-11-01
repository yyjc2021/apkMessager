package p000X;

import androidx.lifecycle.SavedStateViewModelFactory;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonArraySerializer;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonLiteralSerializer;
import kotlinx.serialization.json.JsonNullSerializer;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitiveSerializer;

/* renamed from: X.OjH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51055OjH implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3079$t;

    public C51055OjH(int i) {
        this.f3079$t = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3079$t) {
            case 0:
                return new SavedStateViewModelFactory();
            case 1:
                return AbstractC22362AkN.A08(C51411Osn.class, C18N.A10(), new C51134Oki(12));
            case 2:
                SerialDescriptor serialDescriptor = C48003Mru.A02;
                return new C2WP(OIH.A01);
            case 3:
                Arrays.copyOf(new Object[0], 0);
                return C0Es.A00;
            case 4:
            case 5:
            case 6:
            case 7:
                return C0Es.A00;
            case 8:
                return new QGn();
            case 9:
                JsonElementSerializer jsonElementSerializer = JsonElementSerializer.A00;
                return JsonPrimitiveSerializer.A00;
            case 10:
                JsonElementSerializer jsonElementSerializer2 = JsonElementSerializer.A00;
                return JsonNullSerializer.A00;
            case 11:
                JsonElementSerializer jsonElementSerializer3 = JsonElementSerializer.A00;
                return JsonLiteralSerializer.A00;
            case 12:
                JsonElementSerializer jsonElementSerializer4 = JsonElementSerializer.A00;
                return JsonObjectSerializer.A00;
            case 13:
                JsonElementSerializer jsonElementSerializer5 = JsonElementSerializer.A00;
                return JsonArraySerializer.A00;
            default:
                return null;
        }
    }
}
