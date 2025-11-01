package com.facebook.soloader;

import android.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;

/* loaded from: classes.dex */
public class SoLoaderULErrorFactory {
    public static boolean corruptedLibName(String str) {
        Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
        if (!matcher.find()) {
            return false;
        }
        Log.w("SoLoader", AbstractC10760Rg.A0Z("Library name is corrupted, contains non-ASCII characters ", matcher.group()));
        return true;
    }

    public static SoLoaderULError create(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        String strA0k = AbstractC10760Rg.A0k(" (soName: ", str, ")");
        SoLoaderULError soLoaderCorruptedLibNameError = (unsatisfiedLinkError.getMessage() == null || !unsatisfiedLinkError.getMessage().contains("ELF")) ? corruptedLibName(str) ? new SoLoaderCorruptedLibNameError(str, AbstractC10760Rg.A0k("corrupted lib name: ", unsatisfiedLinkError.toString(), strA0k)) : new SoLoaderULError(str, AbstractC10760Rg.A0Z(unsatisfiedLinkError.toString(), strA0k)) : new SoLoaderCorruptedLibFileError(str, AbstractC10760Rg.A0Z(unsatisfiedLinkError.toString(), strA0k));
        soLoaderCorruptedLibNameError.initCause(unsatisfiedLinkError);
        return soLoaderCorruptedLibNameError;
    }
}
