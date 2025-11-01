package com.facebook.wearable.common.comms.hera.shared.context;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class HeraContext {
    public final Map instances = C18N.A10();
    public final Map factories = C18N.A10();

    @NeverInline
    public final Object getObject(String str) {
        C24750yX.A0G(str, 0);
        Object obj = this.instances.get(str);
        if (obj != null) {
            return obj;
        }
        Function0 function0 = (Function0) this.factories.get(str);
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public final /* synthetic */ HeraContext provide(Object obj) {
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public final Object requireObject(String str) {
        C24750yX.A0G(str, 0);
        Object object = getObject(str);
        if (object != null) {
            return object;
        }
        throw AnonymousClass001.A0O();
    }

    public final void reset() {
        this.instances.clear();
        this.factories.clear();
    }

    public final /* synthetic */ Object getObject() {
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public final HeraContext provide(String str, Object obj) {
        C24750yX.A0I(str, obj);
        this.instances.put(str, obj);
        return this;
    }

    public final /* synthetic */ Object requireObject() {
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public final Function0 provide(String str, Function0 function0) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(function0, 1);
        return (Function0) this.factories.put(str, function0);
    }

    public final /* synthetic */ Function0 provide(Function0 function0) {
        throw AnonymousClass001.A0q("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }
}
