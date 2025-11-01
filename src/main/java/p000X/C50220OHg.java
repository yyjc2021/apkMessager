package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.AbstractCollection;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OHg */
/* loaded from: classes9.dex */
public final class C50220OHg implements Predicate {

    /* renamed from: $t */
    public final int f3027$t;
    public final Object A00;

    public C50220OHg(Object obj, int i) {
        this.f3027$t = i;
        this.A00 = obj;
    }

    public static Object A00(Stream stream, Function1 function1) {
        return stream.filter(new C50220OHg(function1, 0)).collect(Collectors.toList());
    }

    @Override // java.util.function.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        switch (this.f3027$t) {
            case 1:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                return mediaResource.A0G == this.A00;
            case 2:
                return ((AbstractCollection) this.A00).add(obj);
            default:
                return AbstractC165627oS.A1Z(obj, (Function1) this.A00);
        }
    }

    public C50220OHg(Function1 function1, int i) {
        this.f3027$t = i;
        this.A00 = function1;
    }
}
