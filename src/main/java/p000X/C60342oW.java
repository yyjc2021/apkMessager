package p000X;

import android.os.Bundle;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.2oW */
/* loaded from: classes2.dex */
public final class C60342oW {
    public C49V A00;

    /* JADX WARN: Removed duplicated region for block: B:61:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public D3O A00(Bundle bundle) {
        Integer num;
        Throwable th;
        ArrayList<String> stringArrayList;
        int i = bundle.getInt(TraceFieldType.ErrorCode, 1);
        Bundle bundle2 = (Bundle) bundle.getParcelable("exception");
        Throwable th2 = null;
        if (bundle2 != null) {
            try {
                th = (Throwable) bundle2.getSerializable("exception");
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                num = th != null ? C0RG.A00 : C0RG.A0N;
                th2 = th;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                this.A00.CqS(th);
                num = C0RG.A0C;
                if (num == C0RG.A0N) {
                    num = C0RG.A01;
                }
                String string = bundle.getString("stringified_exception");
                stringArrayList = bundle.getStringArrayList("exception_hierarchies");
                ImmutableList.Builder builder = ImmutableList.builder();
                if (stringArrayList != null) {
                }
                ImmutableList immutableListBuild = builder.build();
                D3O d3o = new D3O();
                d3o.A00 = i;
                d3o.A04 = th2;
                d3o.A02 = num;
                d3o.A03 = string;
                d3o.A01 = immutableListBuild;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d3o;
            }
        } else {
            num = C0RG.A0N;
        }
        if (num == C0RG.A0N && !bundle.getBoolean("serialization_result", true)) {
            num = C0RG.A01;
        }
        String string2 = bundle.getString("stringified_exception");
        stringArrayList = bundle.getStringArrayList("exception_hierarchies");
        ImmutableList.Builder builder2 = ImmutableList.builder();
        if (stringArrayList != null) {
            ImmutableList.Builder builder3 = ImmutableList.builder();
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (strA0h.equals("--")) {
                    builder2.add((Object) builder3.build());
                    builder3 = ImmutableList.builder();
                } else {
                    builder3.add((Object) strA0h);
                }
            }
        }
        ImmutableList immutableListBuild2 = builder2.build();
        D3O d3o2 = new D3O();
        d3o2.A00 = i;
        d3o2.A04 = th2;
        d3o2.A02 = num;
        d3o2.A03 = string2;
        d3o2.A01 = immutableListBuild2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d3o2;
    }
}
