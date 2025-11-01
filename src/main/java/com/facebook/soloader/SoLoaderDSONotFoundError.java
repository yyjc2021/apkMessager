package com.facebook.soloader;

import android.content.Context;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AnonymousClass001;
import p000X.C15G;

/* loaded from: classes.dex */
public class SoLoaderDSONotFoundError extends SoLoaderULError {
    public static SoLoaderDSONotFoundError create(String str, Context context, C15G[] c15gArr) {
        StringBuilder sbA0o = AnonymousClass001.A0o("couldn't find DSO to load: ");
        sbA0o.append(str);
        sbA0o.append("\n\texisting SO sources: ");
        for (int i = 0; i < c15gArr.length; i++) {
            sbA0o.append("\n\t\tSoSource ");
            sbA0o.append(i);
            sbA0o.append(": ");
            C15G c15g = c15gArr[i];
            sbA0o.append(c15g != null ? c15g.toString() : StrictModeDI.empty);
        }
        if (context != null) {
            sbA0o.append("\n\tNative lib dir: ");
            AnonymousClass001.A1I(sbA0o, context.getApplicationInfo().nativeLibraryDir);
        }
        return new SoLoaderDSONotFoundError(str, sbA0o.toString());
    }

    public SoLoaderDSONotFoundError(String str, String str2) {
        super(str, str2);
    }

    public SoLoaderDSONotFoundError(String str) {
        super(str);
    }
}
