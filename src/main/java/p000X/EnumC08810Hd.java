package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0Hd */
/* loaded from: classes.dex */
public abstract class EnumC08810Hd extends Enum {
    public static final /* synthetic */ EnumC08810Hd[] A00;
    public static final EnumC08810Hd A01;
    public static final EnumC08810Hd A02 = new EnumC08810Hd() { // from class: X.0He
        @Override // p000X.EnumC08810Hd
        public String A01(Uri uri) {
            return uri.getQueryParameter("__fbs_k");
        }

        @Override // p000X.EnumC08810Hd
        public Set A02() {
            return Collections.singleton("__fbs_s");
        }
    };
    public int versionNumber;

    public abstract Set A02();

    static {
        EnumC08810Hd enumC08810Hd = new EnumC08810Hd() { // from class: X.0Hf
            public final Set unsignedParametersForVersion;

            {
                int i = this.versionNumber;
                this.unsignedParametersForVersion = new HashSet(Arrays.asList(AbstractC10760Rg.A0F(i, "__fbs_v", "_", "k"), AbstractC10760Rg.A0F(i, "__fbs_v", "_", MDp.__redex_internal_original_name), AbstractC10760Rg.A0F(i, "__fbs_v", "_", "sa")));
            }

            @Override // p000X.EnumC08810Hd
            public Set A02() {
                return this.unsignedParametersForVersion;
            }
        };
        A01 = enumC08810Hd;
        A00 = new EnumC08810Hd[]{A02, enumC08810Hd};
    }

    public static EnumC08810Hd[] values() {
        return (EnumC08810Hd[]) A00.clone();
    }

    public String A01(Uri uri) {
        return uri.getQueryParameter(AbstractC10760Rg.A0i("__fbs_v", "_k", this.versionNumber));
    }

    public EnumC08810Hd(String str, int i, int i2) {
        super(str, i);
        this.versionNumber = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x002d, code lost:
    
        r6.add(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashSet A00(Uri uri) throws NumberFormatException {
        String[] strArrSplit;
        int length;
        HashSet hashSet = new HashSet(values().length);
        String queryParameter = uri.getQueryParameter("__fbs_v");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                if (Integer.parseInt(queryParameter, 10) == 1) {
                    EnumC08810Hd[] enumC08810HdArrValues = values();
                    int length2 = enumC08810HdArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i >= length2) {
                            break;
                        }
                        EnumC08810Hd enumC08810Hd = enumC08810HdArrValues[i];
                        if (enumC08810Hd.versionNumber == 1) {
                            break;
                        }
                        i++;
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        String queryParameter2 = uri.getQueryParameter("__fbs_vs");
        if (!TextUtils.isEmpty(queryParameter2) && (length = (strArrSplit = queryParameter2.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1)).length) != 0) {
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    int i3 = Integer.parseInt(strArrSplit[i2], 10);
                    if (i3 != 1) {
                        EnumC08810Hd[] enumC08810HdArrValues2 = values();
                        int length3 = enumC08810HdArrValues2.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 < length3) {
                                EnumC08810Hd enumC08810Hd2 = enumC08810HdArrValues2[i4];
                                if (enumC08810Hd2.versionNumber == i3) {
                                    hashSet.add(enumC08810Hd2);
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
            }
        }
        return hashSet;
    }
}
