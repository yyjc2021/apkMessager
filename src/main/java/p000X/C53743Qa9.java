package p000X;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.Qa9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C53743Qa9 {
    public static final Pattern A02;
    public String A00;
    public final Uri A01;

    static {
        Pattern patternCompile = Pattern.compile("^(.*\\/)(live-dash.*)");
        C24750yX.A0C(patternCompile);
        A02 = patternCompile;
    }

    public C53743Qa9(Uri uri) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        Uri uriBuild = builderBuildUpon.build();
        C24750yX.A0C(uriBuild);
        this.A01 = uriBuild;
        String path = uriBuild.getPath();
        if (path != null) {
            Matcher matcher = A02.matcher(path);
            if (matcher.find() && matcher.groupCount() == 2) {
                this.A00 = matcher.group(2);
            }
        }
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (!(obj instanceof C53743Qa9)) {
            return false;
        }
        Object obj3 = this.A00;
        if (obj3 != null) {
            obj2 = ((C53743Qa9) obj).A00;
        } else {
            obj3 = this.A01;
            obj2 = ((C53743Qa9) obj).A01;
        }
        return C24750yX.areEqual(obj3, obj2);
    }

    public int hashCode() {
        String str = this.A00;
        return str != null ? str.hashCode() : this.A01.hashCode();
    }

    public String toString() {
        return C24750yX.A03(this.A01);
    }
}
