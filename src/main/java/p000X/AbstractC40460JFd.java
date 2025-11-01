package p000X;

import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.JFd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40460JFd {
    @Deprecated(message = "Use fragment model version instead. See fburl.com/androidtypemodel", replaceWith = @ReplaceWith(expression = "hasAsrCaptions(VideoCaptionFragment?)", imports = {}))
    public static final boolean A00(C56522SCd c56522SCd) {
        if (c56522SCd != null && c56522SCd.A0V(-1099189116)) {
            ImmutableList immutableListA0Y = c56522SCd.A0Y();
            C24750yX.A0C(immutableListA0Y);
            if (!(immutableListA0Y instanceof Collection) || !immutableListA0Y.isEmpty()) {
                Iterator<E> it = immutableListA0Y.iterator();
                while (it.hasNext()) {
                    if ("asr".equals(((BaseModelWithTree) it.next()).A0T(-1097462182))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
