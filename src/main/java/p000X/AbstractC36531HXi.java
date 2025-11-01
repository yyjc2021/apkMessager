package p000X;

import android.util.JsonReader;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.io.StringReader;
import java.util.Random;

/* renamed from: X.HXi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36531HXi {
    public static final Random A00 = new Random();

    public static final HYD A00(L00 l00, String str) {
        C40830JUh c40830JUh;
        if (str == null) {
            return null;
        }
        C24750yX.A0G(C0RG.A01, 1);
        int iNextInt = A00.nextInt();
        l00.ASO(3, iNextInt);
        l00.ASI(3, iNextInt, Property.SYMBOL_Z_ORDER_SOURCE, "");
        AbstractC40851qU.A01("GraphQLBloksParse.parseBloksBundleTreeWithData");
        l00.currentMonotonicTimestamp();
        try {
            try {
                JsonReader jsonReader = new JsonReader(new StringReader(str));
                try {
                    C36524HXb c36524HXb = new C36524HXb(jsonReader);
                    c36524HXb.BlV();
                    C36532HXk c36532HXkA00 = C36532HXk.A00(c36524HXb);
                    C24750yX.A0C(c36532HXkA00);
                    JP0 jp0 = c36532HXkA00.A00;
                    if (jp0 == null || (c40830JUh = jp0.A00) == null) {
                        jsonReader.close();
                        l00.ASL(3, iNextInt);
                        AbstractC40851qU.A00();
                        return null;
                    }
                    l00.currentMonotonicTimestamp();
                    HYD hydA01 = HYD.A01(new C40086J0a(), c40830JUh, null);
                    jsonReader.close();
                    l00.ASM(3, iNextInt);
                    AbstractC40851qU.A00();
                    return hydA01;
                } finally {
                }
            } catch (IOException e) {
                AbstractC36971HgL.A03("BloksBundleParser", e);
                if (0 != 0) {
                    l00.ASM(3, iNextInt);
                } else {
                    l00.ASL(3, iNextInt);
                }
                AbstractC40851qU.A00();
                return null;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                l00.ASM(3, iNextInt);
            } else {
                l00.ASL(3, iNextInt);
            }
            AbstractC40851qU.A00();
            throw th;
        }
    }
}
