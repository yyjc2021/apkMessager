package p000X;

import android.content.Intent;
import com.facebook.location.platform.api.Location;
import java.util.regex.Pattern;

/* renamed from: X.0Q4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Q4 {
    public String A00;
    public Pattern A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r2
      0x000a: PHI (r2v7 char) = 
      (r2v0 char)
      (r2v0 char)
      (r2v0 char)
      (r2v1 char)
      (r2v0 char)
      (r2v2 char)
      (r2v0 char)
      (r2v0 char)
      (r2v3 char)
      (r2v0 char)
      (r2v0 char)
      (r2v0 char)
      (r2v4 char)
      (r2v0 char)
      (r2v5 char)
      (r2v0 char)
      (r2v6 char)
     binds: [B:3:0x0007, B:57:0x00c3, B:54:0x00b8, B:55:0x00ba, B:51:0x00ad, B:52:0x00af, B:48:0x00a3, B:45:0x0098, B:46:0x009a, B:42:0x008e, B:39:0x0085, B:36:0x007b, B:37:0x007d, B:33:0x0070, B:34:0x0072, B:30:0x0065, B:31:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(Intent intent, C0Q4 c0q4) {
        Object component;
        String str = c0q4.A00;
        char c = '\uffff';
        switch (str.hashCode()) {
            case -1422950858:
                if (str.equals("action")) {
                    return intent.getAction();
                }
                switch (c) {
                    case 1:
                        if (intent.getComponent() != null) {
                            component = intent.getComponent();
                            break;
                        }
                        return null;
                    case 2:
                        if (intent.getExtras() != null && !intent.getExtras().isEmpty()) {
                            component = intent.getExtras();
                            break;
                        }
                        return null;
                    case 3:
                        return intent.getPackage();
                    case 4:
                        if (intent.getSourceBounds() != null) {
                            component = intent.getSourceBounds();
                            break;
                        }
                        return null;
                    case 5:
                        return intent.getDataString();
                    case 6:
                        return intent.getType();
                    case 7:
                        if (AbstractC08790Hb.A00(intent) != null) {
                            component = AbstractC08790Hb.A00(intent);
                            break;
                        }
                        return null;
                    case '\b':
                        if (intent.getSelector() != null) {
                            component = intent.getSelector();
                            break;
                        }
                        return null;
                    case '\t':
                        if (intent.getCategories() != null) {
                            component = intent.getCategories();
                            break;
                        }
                        return null;
                    default:
                        return null;
                }
                return component.toString();
            case -1399907075:
                if (str.equals("component")) {
                    c = 1;
                }
                switch (c) {
                }
                return component.toString();
            case -1289032093:
                if (str.equals(Location.EXTRAS)) {
                    c = 2;
                }
                switch (c) {
                }
                return component.toString();
            case -807062458:
                if (!str.equals("package")) {
                    switch (c) {
                    }
                    return component.toString();
                }
                return intent.getPackage();
            case -244824231:
                if (str.equals("source_bounds")) {
                    c = 4;
                }
                switch (c) {
                }
                return component.toString();
            case 3076010:
                if (!str.equals("data")) {
                }
                return intent.getDataString();
            case 3575610:
                if (!str.equals("type")) {
                }
                return intent.getType();
            case 918252282:
                if (str.equals("clipdata")) {
                    c = 7;
                }
                switch (c) {
                }
                return component.toString();
            case 1191572447:
                if (str.equals("selector")) {
                    c = '\b';
                }
                switch (c) {
                }
                return component.toString();
            case 1296516636:
                if (str.equals("categories")) {
                    c = '\t';
                }
                switch (c) {
                }
                return component.toString();
        }
    }
}
