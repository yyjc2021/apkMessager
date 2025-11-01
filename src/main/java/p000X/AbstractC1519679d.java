package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.79d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1519679d implements InterfaceC50532OXf {
    public final long A00;
    public final EnumC94414bQ A01;
    public final Summary A02;
    public final Object A03;

    public AbstractC1519679d(EnumC94414bQ enumC94414bQ, Summary summary, Object obj, long j) {
        this.A03 = obj;
        this.A01 = enumC94414bQ;
        this.A00 = j;
        this.A02 = summary;
    }

    public Collection A00() {
        Object obj = this.A03;
        return obj == null ? RegularImmutableSet.A05 : obj instanceof Map ? ((Map) obj).values() : obj instanceof Collection ? (Collection) obj : new SingletonImmutableSet(obj);
    }

    @Override // p000X.InterfaceC50532OXf
    public EnumC94414bQ Apw() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50532OXf
    public Object BAr() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50532OXf
    public /* bridge */ /* synthetic */ InterfaceC44249KtV BGv() {
        return this.A02;
    }
}
