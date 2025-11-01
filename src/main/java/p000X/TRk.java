package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes11.dex */
public final class TRk {
    public static final ImmutableMap A01;
    public final Context A00 = FbInjector.A00();

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("USD", Integer.valueOf(R.integer._name_removed__res_0x7f0c001e));
        builder.put("PHP", Integer.valueOf(R.integer._name_removed__res_0x7f0c0019));
        builder.put("EUR", Integer.valueOf(R.integer._name_removed__res_0x7f0c0017));
        builder.put("THB", Integer.valueOf(R.integer._name_removed__res_0x7f0c0028));
        builder.put("GBP", Integer.valueOf(R.integer._name_removed__res_0x7f0c0011));
        A01 = ECF.A16(builder, "PEN", Integer.valueOf(R.integer._name_removed__res_0x7f0c000a));
    }

    public static final TRk A00() {
        return new TRk();
    }
}
