package p000X;

import android.content.res.XmlResourceParser;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public abstract class NBR {
    public static final Object A00 = AnonymousClass001.A0S();
    public static volatile ArrayList A01;

    public static String A00(XmlResourceParser xmlResourceParser, String str) {
        String attributeValue = xmlResourceParser.getAttributeValue(AnonymousClass000.A00(238), str);
        return attributeValue == null ? xmlResourceParser.getAttributeValue(null, str) : attributeValue;
    }
}
