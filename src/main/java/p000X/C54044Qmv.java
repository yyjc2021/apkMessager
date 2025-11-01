package p000X;

import com.facebook.location.platform.api.Location;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qmv */
/* loaded from: classes10.dex */
public final class C54044Qmv {
    public HashMap A00;
    public HashMap A01;
    public HashMap A02;
    public HashMap A03;
    public boolean A04;
    public HashMap A05;

    public C54044Qmv(C53763Qaa c53763Qaa) {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A03 = mapA0w;
        mapA0w.putAll(c53763Qaa.A03);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        this.A02 = mapA0w2;
        mapA0w2.putAll(c53763Qaa.A02);
        HashMap mapA0w3 = AnonymousClass001.A0w();
        this.A00 = mapA0w3;
        mapA0w3.putAll(c53763Qaa.A00);
        HashMap mapA0w4 = AnonymousClass001.A0w();
        this.A01 = mapA0w4;
        mapA0w4.putAll(c53763Qaa.A01);
        this.A05 = AnonymousClass001.A0w();
    }

    public static C54044Qmv A00(Q8L q8l, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("mTypeToTracksMap");
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            PfR pfRA00 = Q8K.A00(jSONObject2.getInt("TrackType"));
            JSONArray jSONArray2 = jSONObject2.getJSONArray("TrackMap");
            int length = jSONArray2.length();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                int i3 = jSONObject3.getInt("TrackIndex");
                JSONObject jSONObject4 = jSONObject3.getJSONObject("MediaTrackComposition");
                C24750yX.A0G(jSONObject4, 0);
                String string = jSONObject4.getString("mName");
                long j = jSONObject4.getLong("startAtTimeUs");
                PfR pfRA002 = Q8K.A00(jSONObject4.getInt("trackType"));
                JSONArray jSONArray3 = jSONObject4.getJSONArray("segments");
                C24750yX.A0C(jSONArray3);
                int length2 = jSONArray3.length();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int i4 = 0; i4 < length2; i4++) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i4);
                    C24750yX.A0C(jSONObject5);
                    String strOptString = jSONObject5.optString("mSourceFile");
                    URL url = null;
                    File fileA0G = strOptString.length() == 0 ? null : AnonymousClass001.A0G(strOptString);
                    String strOptString2 = jSONObject5.optString("mUrl");
                    if (strOptString2.length() != 0) {
                        url = new URL(strOptString2);
                    }
                    C53977QkE c53977QkE = C51764P1g.A03;
                    JSONObject jSONObject6 = jSONObject5.getJSONObject("mSourceTimeRange");
                    C24750yX.A0C(jSONObject6);
                    C51764P1g c51764P1gA03 = c53977QkE.A03(jSONObject6);
                    long j2 = jSONObject5.getLong("mPhotoDurationUs");
                    int i5 = jSONObject5.getInt("mOutputFps");
                    long j3 = jSONObject5.getInt("mMediaOriginalDurationMs");
                    C53897QiD c53897QiD = new C53897QiD(fileA0G);
                    c53897QiD.A03 = c51764P1gA03;
                    c53897QiD.A02 = j2;
                    c53897QiD.A00 = i5;
                    c53897QiD.A04.A02 = url;
                    c53897QiD.A01 = j3;
                    arrayListA0t.add(c53897QiD.A00());
                }
                C53936QjG c53936QjG = new C53936QjG(pfRA002, string, j);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    c53936QjG.A03(AbstractC50863Ofy.A0W(it));
                }
                JSONArray jSONArray4 = jSONObject4.getJSONArray("timelineSpeedList");
                C24750yX.A0C(jSONArray4);
                int length3 = jSONArray4.length();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int iA09 = 0;
                while (iA09 < length3) {
                    JSONObject jSONObject7 = jSONArray4.getJSONObject(iA09);
                    C24750yX.A0C(jSONObject7);
                    C52850PuV c52850PuV = new C52850PuV();
                    C53977QkE c53977QkE2 = C51764P1g.A03;
                    JSONObject jSONObject8 = jSONObject7.getJSONObject("targetTimeRange");
                    C24750yX.A0C(jSONObject8);
                    c52850PuV.A01 = c53977QkE2.A03(jSONObject8);
                    c52850PuV.A00 = (float) jSONObject7.getDouble(Location.SPEED);
                    iA09 = ECK.A09(c52850PuV, arrayListA0t2, iA09);
                }
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    C52850PuV c52850PuV2 = (C52850PuV) it2.next();
                    c53936QjG.A02(c52850PuV2.A01, c52850PuV2.A00);
                }
                JSONArray jSONArray5 = jSONObject4.getJSONArray("timelineEffects");
                C24750yX.A0C(jSONArray5);
                Iterator it3 = A01(q8l, jSONArray5).iterator();
                while (it3.hasNext()) {
                    c53936QjG.A04((C53906QiN) it3.next());
                }
                mapA0w2.put(Integer.valueOf(i3), new C53778Qax(c53936QjG));
            }
            mapA0w.put(pfRA00, mapA0w2);
        }
        C53763Qaa c53763Qaa = new C53763Qaa();
        Iterator itA11 = AnonymousClass001.A11(mapA0w);
        while (itA11.hasNext()) {
            Iterator itA112 = AnonymousClass001.A11((AbstractMap) itA11.next());
            while (itA112.hasNext()) {
                c53763Qaa.A04((C53778Qax) itA112.next());
            }
        }
        JSONArray jSONArray6 = jSONObject.getJSONArray("mTrackTypeToTimelineEffects");
        HashMap mapA0w3 = AnonymousClass001.A0w();
        int length4 = jSONArray6.length();
        for (int i6 = 0; i6 < length4; i6++) {
            JSONObject jSONObject9 = jSONArray6.getJSONObject(i6);
            mapA0w3.put(Q8K.A00(jSONObject9.getInt("TrackType")), A01(q8l, jSONObject9.getJSONArray("TimelineEffects")));
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w3);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Iterator itA102 = AbstractC22353AkE.A10(entryA13.getValue());
            while (itA102.hasNext()) {
                C53906QiN c53906QiN = (C53906QiN) itA102.next();
                c53763Qaa.A01(c53906QiN.A00, (PfR) entryA13.getKey(), c53906QiN.A01);
            }
        }
        return new C54044Qmv(c53763Qaa);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static ArrayList A01(Q8L q8l, JSONArray jSONArray) throws JSONException {
        String string;
        MediaEffect p6t;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (q8l != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C24750yX.A0G(jSONObject, 0);
                C53977QkE c53977QkE = C51764P1g.A03;
                JSONObject jSONObject2 = jSONObject.getJSONObject("targetTimeRange");
                C24750yX.A0C(jSONObject2);
                C51764P1g c51764P1gA03 = c53977QkE.A03(jSONObject2);
                JSONObject jSONObject3 = jSONObject.getJSONObject("mediaEffect");
                C24750yX.A0C(jSONObject3);
                if (jSONObject3.length() != 0 && jSONObject3.has("class") && (string = jSONObject3.getString("class")) != null) {
                    switch (string.hashCode()) {
                        case -2020226837:
                            if (string.equals("LayoutMediaEffect")) {
                                p6t = new P6X((float) jSONObject3.optDouble("leftPercentage", 0.0d), (float) jSONObject3.optDouble("topPercentage", 0.0d), (float) jSONObject3.optDouble("scale", 1.0d), (float) jSONObject3.optDouble("rotation", 0.0d), (float) jSONObject3.optDouble("baseScale", 1.0d), jSONObject3.optBoolean("hflip", false), jSONObject3.optBoolean("isVisible", true));
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case -1940216469:
                            if (string.equals("VolumeEffect")) {
                                p6t = new P6T((float) jSONObject3.getDouble("volumedB"));
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case -1709788930:
                            if (string.equals("NestedMediaEffect")) {
                                String string2 = jSONObject3.getString("parentTrackName");
                                String string3 = jSONObject3.getString("childTrackName");
                                C24750yX.A0F(string2);
                                C24750yX.A0F(string3);
                                C18P.A1I(string2, string3);
                                P6J p6j = new P6J();
                                p6j.A01 = string2;
                                p6j.A00 = string3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                p6t = p6j;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case -396784819:
                            if (string.equals("FadeEffect")) {
                                float f = (float) jSONObject3.getDouble("startVolumedB");
                                float f2 = (float) jSONObject3.getDouble("endVolumedB");
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("timeRange");
                                C24750yX.A0C(jSONObject4);
                                C51764P1g c51764P1gA032 = c53977QkE.A03(jSONObject4);
                                P6N p6n = new P6N();
                                p6n.A01 = f;
                                p6n.A00 = f2;
                                p6n.A02 = new C51764P1g(TimeUnit.SECONDS, -1L, -1L);
                                p6n.A03(c51764P1gA032);
                                p6t = p6n;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case 97447543:
                            if (string.equals("AlphaMediaEffect")) {
                                float fOptDouble = (float) jSONObject3.optDouble("opacity", 1.0d);
                                P6V p6v = new P6V();
                                p6v.A00 = fOptDouble;
                                p6t = p6v;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case 230793425:
                            if (string.equals("PitchEffect")) {
                                float f3 = (float) jSONObject3.getDouble("pitch");
                                P6M p6m = new P6M();
                                p6m.A00 = f3;
                                p6t = p6m;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case 408618437:
                            if (string.equals("CropMediaEffect")) {
                                float fOptDouble2 = (float) jSONObject3.optDouble("positionX", 0.0d);
                                float fOptDouble3 = (float) jSONObject3.optDouble("positionY", 0.0d);
                                float fOptDouble4 = (float) jSONObject3.optDouble("scale", 1.0d);
                                float fOptDouble5 = (float) jSONObject3.optDouble("rotation", 0.0d);
                                float fOptDouble6 = (float) jSONObject3.optDouble("cropAspectRatio", 0.0d);
                                boolean zOptBoolean = jSONObject3.optBoolean("disableCropping", false);
                                P6R p6r = new P6R();
                                p6r.A01 = fOptDouble2;
                                p6r.A02 = fOptDouble3;
                                p6r.A04 = fOptDouble4;
                                p6r.A03 = fOptDouble5;
                                p6r.A00 = fOptDouble6;
                                p6r.A05 = zOptBoolean;
                                p6t = p6r;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case 784771049:
                            if (string.equals("MaskMediaEffect")) {
                                String string4 = jSONObject3.getString("shapeType");
                                float fOptDouble7 = (float) jSONObject3.optDouble("widthPercentage", 1.0d);
                                float fOptDouble8 = (float) jSONObject3.optDouble("heightPercentage", 1.0d);
                                float fOptDouble9 = (float) jSONObject3.optDouble("centerX", 0.5d);
                                float fOptDouble10 = (float) jSONObject3.optDouble("centerY", 0.5d);
                                float fOptDouble11 = (float) jSONObject3.optDouble("rotation", 0.0d);
                                float fOptDouble12 = (float) jSONObject3.optDouble("cornerRadius", 0.0d);
                                float fOptDouble13 = (float) jSONObject3.optDouble("featherAlpha", 0.01d);
                                boolean zOptBoolean2 = jSONObject3.optBoolean("inverted", false);
                                AbstractC22357AkI.A1P(string4);
                                P6K p6k = new P6K();
                                p6k.A08 = string4;
                                p6k.A06 = fOptDouble7;
                                p6k.A04 = fOptDouble8;
                                p6k.A00 = fOptDouble9;
                                p6k.A01 = fOptDouble10;
                                p6k.A05 = fOptDouble11;
                                p6k.A02 = fOptDouble12;
                                p6k.A03 = fOptDouble13;
                                p6k.A09 = zOptBoolean2;
                                p6t = p6k;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                        case 1614117058:
                            if (string.equals("FbaAudioEffect")) {
                                String string5 = jSONObject3.getString("path");
                                AbstractC22357AkI.A1P(string5);
                                P6L p6l = new P6L();
                                p6l.A00 = string5;
                                p6t = p6l;
                                arrayListA0t.add(new C53906QiN(c51764P1gA03, p6t));
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
        return arrayListA0t;
    }

    public static JSONObject A02(Map.Entry entry) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("TrackType", ((PfR) entry.getKey()).value);
        return jSONObject;
    }

    public static void A03(C54044Qmv c54044Qmv) {
        if (c54044Qmv.A04) {
            return;
        }
        Iterator itA11 = AnonymousClass001.A11(c54044Qmv.A03);
        while (itA11.hasNext()) {
            AbstractMap abstractMap = (AbstractMap) itA11.next();
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10(abstractMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                Object key = entryA13.getKey();
                C53778Qax c53778Qax = (C53778Qax) entryA13.getValue();
                mapA0w.put(key, AnonymousClass001.A0v(c53778Qax.A04));
                c54044Qmv.A05.put(c53778Qax.A01, mapA0w);
            }
        }
        c54044Qmv.A04 = true;
    }

    public static boolean A04(PfR pfR, String str, HashMap map, HashMap map2) {
        if (map.containsKey(pfR)) {
            AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, map);
            abstractMapA10.getClass();
            if (abstractMapA10.containsKey(str)) {
                return true;
            }
        }
        if (map2.containsKey(pfR)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(AbstractC50863Ofy.A10(pfR, map2).values());
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                C53778Qax c53778Qax = (C53778Qax) it.next();
                C24750yX.A0G(str, 0);
                if (c53778Qax.A03.containsKey(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int A05(PfR pfR, String str) {
        if (str.equals("-1")) {
            return -1;
        }
        A03(this);
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, this.A03);
        if (abstractMapA10 == null) {
            return -1;
        }
        Iterator itA10 = AnonymousClass001.A10(abstractMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (((C53778Qax) entryA13.getValue()).A02.startsWith(str)) {
                return AbstractC50864Ofz.A0G(entryA13);
            }
        }
        return -1;
    }

    public C53763Qaa A06() {
        C53763Qaa c53763Qaa = new C53763Qaa();
        Iterator itA11 = AnonymousClass001.A11(this.A03);
        while (itA11.hasNext()) {
            AbstractMap abstractMap = (AbstractMap) itA11.next();
            for (int i = 0; i < abstractMap.size(); i++) {
                C53778Qax c53778Qax = (C53778Qax) AbstractC50863Ofy.A0o(abstractMap, i);
                if (c53778Qax == null) {
                    throw AnonymousClass001.A0L("track composition is null");
                }
                c53763Qaa.A04(c53778Qax);
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(this.A01);
        while (itA10.hasNext()) {
            Iterator itA102 = AnonymousClass001.A10((AbstractMap) C18P.A0g(itA10));
            while (itA102.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                mapA0w.put(entryA13.getValue(), entryA13.getKey());
            }
        }
        Iterator itA103 = AnonymousClass001.A10(this.A00);
        while (itA103.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA103);
            Iterator itA104 = AbstractC22353AkE.A10(entryA132.getValue());
            while (itA104.hasNext()) {
                C53906QiN c53906QiN = (C53906QiN) itA104.next();
                boolean zContainsKey = mapA0w.containsKey(c53906QiN);
                PfR pfR = (PfR) entryA132.getKey();
                C51764P1g c51764P1g = c53906QiN.A00;
                if (zContainsKey) {
                    MediaEffect mediaEffect = c53906QiN.A01;
                    String strA0e = (String) mapA0w.get(c53906QiN);
                    if (strA0e == null) {
                        strA0e = C18O.A0e();
                    }
                    C53763Qaa.A00(c51764P1g, pfR, c53763Qaa, mediaEffect, strA0e);
                } else {
                    c53763Qaa.A01(c51764P1g, pfR, c53906QiN.A01);
                }
            }
        }
        return c53763Qaa;
    }

    public C53778Qax A07(PfR pfR, int i) {
        A03(this);
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, this.A03);
        if (abstractMapA10 != null) {
            return (C53778Qax) AbstractC50863Ofy.A0o(abstractMapA10, i);
        }
        return null;
    }

    public C53778Qax A08(PfR pfR, String str) {
        Number numberA0m;
        Map map = (Map) this.A02.get(pfR);
        if (map == null || (numberA0m = C18N.A0m(str, map)) == null) {
            return null;
        }
        return A07(pfR, numberA0m.intValue());
    }

    public C53906QiN A09(PfR pfR, String str) {
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, this.A01);
        if (abstractMapA10 != null && abstractMapA10.containsKey(str)) {
            return (C53906QiN) abstractMapA10.get(str);
        }
        HashMap map = this.A03;
        if (map.containsKey(pfR)) {
            Iterator itA11 = AnonymousClass001.A11(AbstractC50863Ofy.A10(pfR, map));
            while (itA11.hasNext()) {
                C53778Qax c53778Qax = (C53778Qax) itA11.next();
                C24750yX.A0G(str, 0);
                C53906QiN c53906QiN = (C53906QiN) c53778Qax.A03.get(str);
                if (c53906QiN != null) {
                    return c53906QiN;
                }
            }
        }
        return null;
    }

    public String A0A() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            HashMap map = this.A03;
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                JSONObject jSONObjectA02 = A02(entryA13);
                AbstractMap abstractMap = (AbstractMap) entryA13.getValue();
                JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                Iterator itA102 = AnonymousClass001.A10(abstractMap);
                while (itA102.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("TrackIndex", entryA132.getKey());
                    jSONObjectA152.put("MediaTrackComposition", entryA132.getValue().hashCode());
                    jSONArrayA122.put(jSONObjectA152);
                }
                jSONObjectA02.put("TrackMap", jSONArrayA122);
                jSONArrayA12.put(jSONObjectA02);
            }
            jSONObjectA15.put("mTypeToTracksMap", jSONArrayA12);
            HashMap map2 = this.A00;
            JSONArray jSONArrayA123 = AbstractC44810L6p.A12();
            Iterator itA103 = AnonymousClass001.A10(map2);
            while (itA103.hasNext()) {
                Map.Entry entryA133 = AnonymousClass001.A13(itA103);
                JSONObject jSONObjectA022 = A02(entryA133);
                List list = (List) entryA133.getValue();
                JSONArray jSONArrayA124 = AbstractC44810L6p.A12();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArrayA124.put(it.next().hashCode());
                }
                jSONObjectA022.put("TimelineEffects", jSONArrayA124);
                jSONArrayA123.put(jSONObjectA022);
            }
            jSONObjectA15.put("mTrackTypeToTimelineEffects", jSONArrayA123);
            return jSONObjectA15.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public String A0B() throws IOException {
        try {
            return A0G().toString();
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    public HashMap A0C(PfR pfR) {
        HashMap mapA0w = AnonymousClass001.A0w();
        List listA14 = AbstractC50863Ofy.A14(pfR, this.A00);
        if (listA14 != null && !listA14.isEmpty()) {
            mapA0w.put(AbstractC22354AkF.A0r(), listA14);
        }
        HashMap mapA0E = A0E(pfR);
        if (mapA0E != null) {
            Iterator itA10 = AnonymousClass001.A10(mapA0E);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C53778Qax c53778Qax = (C53778Qax) entryA13.getValue();
                Object key = entryA13.getKey();
                List list = c53778Qax.A07;
                if (!list.isEmpty()) {
                    mapA0w.put(key, list);
                }
            }
        }
        return mapA0w;
    }

    public HashMap A0D(PfR pfR) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, this.A01);
        if (abstractMapA10 != null && !abstractMapA10.isEmpty()) {
            mapA0w.put("-1", abstractMapA10);
        }
        HashMap mapA0E = A0E(pfR);
        if (mapA0E != null) {
            Iterator itA10 = AnonymousClass001.A10(mapA0E);
            while (itA10.hasNext()) {
                C53778Qax c53778Qax = (C53778Qax) C18P.A0g(itA10);
                String str = c53778Qax.A02;
                LinkedHashMap linkedHashMap = c53778Qax.A03;
                if (!linkedHashMap.isEmpty()) {
                    mapA0w.put(str, linkedHashMap);
                }
            }
        }
        return mapA0w;
    }

    public HashMap A0E(PfR pfR) {
        A03(this);
        HashMap map = this.A03;
        if (map.get(pfR) != null) {
            return (HashMap) map.get(pfR);
        }
        return null;
    }

    public List A0F(PfR pfR, int i) {
        A03(this);
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, this.A05);
        if (abstractMapA10 != null) {
            return (List) AbstractC50863Ofy.A0o(abstractMapA10, i);
        }
        return null;
    }

    public JSONObject A0G() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        HashMap map = this.A03;
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            JSONObject jSONObjectA02 = A02(entryA13);
            AbstractMap abstractMap = (AbstractMap) entryA13.getValue();
            JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
            Iterator itA102 = AnonymousClass001.A10(abstractMap);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("TrackIndex", entryA132.getKey());
                jSONObjectA152.put("MediaTrackComposition", ((C53778Qax) entryA132.getValue()).A02());
                jSONArrayA122.put(jSONObjectA152);
            }
            jSONObjectA02.put("TrackMap", jSONArrayA122);
            jSONArrayA12.put(jSONObjectA02);
        }
        jSONObjectA15.put("mTypeToTracksMap", jSONArrayA12);
        HashMap map2 = this.A00;
        JSONArray jSONArrayA123 = AbstractC44810L6p.A12();
        Iterator itA103 = AnonymousClass001.A10(map2);
        while (itA103.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA103);
            JSONObject jSONObjectA022 = A02(entryA133);
            List list = (List) entryA133.getValue();
            JSONArray jSONArrayA124 = AbstractC44810L6p.A12();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C53906QiN.A01(it, jSONArrayA124);
            }
            jSONObjectA022.put("TimelineEffects", jSONArrayA124);
            jSONArrayA123.put(jSONObjectA022);
        }
        jSONObjectA15.put("mTrackTypeToTimelineEffects", jSONArrayA123);
        return jSONObjectA15;
    }

    public void A0H() {
        HashMap map = this.A03;
        boolean z = !map.isEmpty();
        RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("type to track map is empty");
        EnumC52176Peg enumC52176Peg = EnumC52176Peg.A07;
        if (!z) {
            throw new C55183Rc3(enumC52176Peg, "media composition validation error", runtimeExceptionA0T);
        }
        Iterator itA11 = AnonymousClass001.A11(map);
        while (itA11.hasNext()) {
            AbstractMap abstractMap = (AbstractMap) itA11.next();
            ArrayList arrayListA0u = AnonymousClass001.A0u(abstractMap.size());
            Iterator itA112 = AnonymousClass001.A11(abstractMap);
            while (itA112.hasNext()) {
                C53778Qax c53778Qax = (C53778Qax) itA112.next();
                List list = c53778Qax.A04;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C52857Pud c52857Pud = AbstractC50863Ofy.A0W(it).A04;
                        c52857Pud.A00();
                        if (c52857Pud.A00 != PeT.A04) {
                            File file = c52857Pud.A01;
                            if (file != null) {
                                boolean zExists = file.exists();
                                FileNotFoundException fileNotFoundException = new FileNotFoundException(AbstractC10760Rg.A0Z("source file not exist. path=", file.getPath()));
                                EnumC52176Peg enumC52176Peg2 = EnumC52176Peg.A06;
                                if (!zExists) {
                                    throw new C55183Rc3(enumC52176Peg2, "media track segment validation error: mSourceFile != null, but file not exist", fileNotFoundException);
                                }
                                boolean zCanRead = file.canRead();
                                IOException iOExceptionA0P = C18O.A0P("source file cannot be read. path=", file.getPath());
                                if (!zCanRead) {
                                    throw new C55183Rc3(enumC52176Peg, "media track segment validation error: mSourceFile != null, but file cannot be read", iOExceptionA0P);
                                }
                            } else {
                                boolean z2 = c52857Pud.A02 != null;
                                IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("url cannot be null");
                                if (!z2) {
                                    throw new C55183Rc3(enumC52176Peg, "media track segment validation error: : mSourceFile == null", illegalArgumentExceptionA0L);
                                }
                            }
                        }
                    }
                }
                String str = c53778Qax.A02;
                if (arrayListA0u.contains(str)) {
                    throw new C55183Rc3(enumC52176Peg, "media composition validation error", AnonymousClass001.A0P("duplicate track name"));
                }
                arrayListA0u.add(str);
            }
        }
    }

    public boolean A0I(PfR pfR) {
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, this.A03);
        if (abstractMapA10 == null) {
            return false;
        }
        Iterator itA10 = AnonymousClass001.A10(abstractMapA10);
        while (itA10.hasNext()) {
            Iterator itA1E = AbstractC50864Ofz.A1E(((C53778Qax) C18P.A0g(itA10)).A06);
            while (itA1E.hasNext()) {
                if (!AbstractC18580mU.A00(((C52850PuV) itA1E.next()).A00, 1.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54044Qmv c54044Qmv = (C54044Qmv) obj;
                if (!AbstractC54086QoK.A0C(this.A03, c54044Qmv.A03) || !AbstractC54086QoK.A0C(this.A00, c54044Qmv.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A03, this.A00);
    }

    public String toString() {
        try {
            return A0G().toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
